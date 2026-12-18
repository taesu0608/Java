package concept.concurrency;

public class Volatile {
    static int count = 0;

    public static void main(String[] args)throws InterruptedException {
        Thread reader = new Thread(() -> {
            int value;
            do {
                value = count; // 반복할 때마다 volatile 필드를 읽음
                System.out.println(value);
            } while (value == 0);
        });

        reader.start();
        Thread.sleep(1000);
        count++; // main 스레드가 0을 읽고 1을 씀
    }
}
