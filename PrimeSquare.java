package thread;


import java.util.Scanner;

public class PrimeSquare {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter a number limit: ");
        int limit = scanner.nextInt();
        
        Thread prime = new Thread(() -> {
            for (int i = 2; i <= limit; i++) {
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

        Thread evenSquare = new Thread(() -> {
            for (int i = 1; i <= limit; i++) {
                if (i % 2 == 0) {
                    int square = (int) i * i; 
                    System.out.println("Even Square thread (" + i + "^2): " + square);
                }
            }
        });

        prime.start();
        evenSquare.start();
        
    }
}

