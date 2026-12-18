package concept.concurrency;

public class Volatile2 {
    private int value = 0;
    private volatile boolean ready = false;

    public static void main(String[] args) throws InterruptedException {
        new Volatile2().runExperiment("실험군", true);
        new Volatile2().runExperiment("대조군", false);
    }

    private void runExperiment(String label, boolean writeValueFirst)
            throws InterruptedException {
        Thread reader = new Thread(() -> {
            while (!ready) {
                Thread.onSpinWait();
            }
            System.out.println(label + " → " + value);
        });

        reader.start();

        if (writeValueFirst) {
            value = 42;
            ready = true;
        } else {
            ready = true;
            Thread.sleep(1_000);
            value = 42;
        }

        reader.join();
    }
}
