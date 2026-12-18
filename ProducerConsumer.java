package thread;

public class ProducerConsumer {

    static Integer data = null;

    static synchronized void put(int v) throws InterruptedException {
        while (data != null) {
        	 ProducerConsumer.class.wait();
        }
        data = v;
        System.out.println("Produced: " + v);
        ProducerConsumer.class.notify();
    }

    static synchronized void take() throws InterruptedException {
        while (data == null) {
        	 ProducerConsumer.class.wait();
        }
        System.out.println("Consumed: " + data);
        data = null;
        ProducerConsumer.class.notify();
    }

    public static void main(String[] args) {
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    put(i);
                }
            } catch (InterruptedException e) {}
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    take();
                }
            } catch (InterruptedException e) {}
        });

        producer.start();
        consumer.start();
    }
}
