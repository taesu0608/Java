package concept.concurrency;

public class Interrupt {
    public static void main(String[] args) {
        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(5_000);
                System.out.println("대기 완료");
            } catch (InterruptedException e) {
                System.out.println("대기 중단");
            }
        });

        worker.start();
        worker.interrupt(); // ma
    }
}
