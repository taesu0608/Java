package concept.concurrency;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * 같은 실험을 여러 번 반복해서 "가끔 터지는" 동시성 버그를 통계로 확인하는 하네스.
 *  - 편의 기법 1: 반복 실행 (TRIALS 회)
 *  - 편의 기법 2: CountDownLatch 출발 신호로 두 스레드를 동시에 출발
 *  - 편의 기법 3: 결과 분포 요약 (정답 횟수 / 최소 / 최대)
 *  - 편의 기법 4: 고친 버전(대조군)과 나란히 비교
 */
public class LockExperiment {
    static final int TRIALS = 50;       // 반복 횟수
    static final int ITER   = 100_000;  // 스레드당 연산 횟수 (원본과 동일)

    // ---- 실험 대상 1: 원본 (decrement 에 락 없음) ----
    static class Broken {
        private final Object lock = new Object();
        int count = 0;
        void increment() { synchronized (lock) { count++; } }
        void decrement() { count--; }                      // 락 없음!
    }

    // ---- 실험 대상 2: 대조군 (둘 다 같은 락) ----
    static class Fixed {
        private final Object lock = new Object();
        int count = 0;
        void increment() { synchronized (lock) { count++; } }
        void decrement() { synchronized (lock) { count--; } }
    }

    interface Target { void inc(); void dec(); int get(); }

    /** 1회 실험: 두 스레드를 '동시에' 출발시켜 최종 count 반환 */
    static int runOnce(Target t) throws InterruptedException {
        CountDownLatch ready = new CountDownLatch(2);   // 두 스레드 준비 완료 대기
        CountDownLatch start = new CountDownLatch(1);   // 출발 신호

        Thread t1 = new Thread(() -> {
            ready.countDown();
            await(start);
            for (int i = 0; i < ITER; i++) t.inc();
        });
        Thread t2 = new Thread(() -> {
            ready.countDown();
            await(start);
            for (int i = 0; i < ITER; i++) t.dec();
        });

        t1.start(); t2.start();
        ready.await();       // 둘 다 출발선에 섰으면
        start.countDown();   // 탕! 동시에 출발
        t1.join(); t2.join();
        return t.get();
    }

    /** TRIALS 회 반복하고 분포를 요약 출력 */
    static void experiment(String name, java.util.function.Supplier<Target> factory) throws InterruptedException {
        List<Integer> results = new ArrayList<>();
        for (int i = 0; i < TRIALS; i++) {
            results.add(runOnce(factory.get()));        // 매 회 새 객체 (상태 오염 방지)
        }
        long correct = results.stream().filter(r -> r == 0).count();
        int min = results.stream().min(Integer::compare).orElse(0);
        int max = results.stream().max(Integer::compare).orElse(0);

        System.out.printf("%n=== %s ===%n", name);
        System.out.printf("정답(0) 횟수 : %d / %d  (%.0f%%)%n", correct, TRIALS, correct * 100.0 / TRIALS);
        System.out.printf("최소 / 최대  : %,d / %,d%n", min, max);
        System.out.println("앞 10회 결과 : " + results.subList(0, Math.min(10, results.size())));
    }

    static void await(CountDownLatch l) {
        try { l.await(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.printf("스레드당 %,d회 x %d번 반복%n", ITER, TRIALS);

        experiment("원본: decrement 락 없음", () -> {
            Broken b = new Broken();
            return new Target() {
                public void inc() { b.increment(); }
                public void dec() { b.decrement(); }
                public int get()  { return b.count; }
            };
        });

        experiment("대조군: 둘 다 synchronized(lock)", () -> {
            Fixed f = new Fixed();
            return new Target() {
                public void inc() { f.increment(); }
                public void dec() { f.decrement(); }
                public int get()  { return f.count; }
            };
        });
    }
}
