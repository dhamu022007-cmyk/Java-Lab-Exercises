package thread;

public class PrimeFact {
    public static void main(String[] args) {
        Thread prime = new Thread(() -> {
            for (int i = 2; i <= 50; i++) {
                boolean isPrime = true;
                for (int j = 2; j <= Math.sqrt(i); j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.println("Prime thread: " + i);
                }
            }
        });

        Thread factorial = new Thread(() -> {
            int f = 1;
            for (int i = 1; i <= 10; i++) {
                f *= i;
                System.out.println("Factorial thread (" + i + "!): " + f);
            }
        });

        prime.start();
        factorial.start();
    }
}
