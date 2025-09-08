public class exp20 {
    volatile boolean running = true;

    public void run() {
        while (running) {
        }
        System.out.println("Stopped running.");
    }

    public static void main(String[] args) throws InterruptedException {
        exp20 demo = new exp20();

        Thread t = new Thread(() -> demo.run());
        t.start();

        Thread.sleep(1000);
        demo.running = false; 
    }
}
