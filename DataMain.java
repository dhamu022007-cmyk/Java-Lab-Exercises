import java.util.Scanner;

/**
 * Data Class
 * @author Dhamodhar Prasanna
 * @version 1.0
 * @since 13-08-2026
 */
class DataSecurity {
    private int data;

    public DataSecurity(int data) {
        this.data = data;
    }

    public int getData() {
        return data;
    }

    public static int encrypt(int number) {
        int d1 = (number / 1000) % 10;
        int d2 = (number / 100) % 10;
        int d3 = (number / 10) % 10;
        int d4 = number % 10;

        int e1 = (d1 + 7) % 10;
        int e2 = (d2 + 7) % 10;
        int e3 = (d3 + 7) % 10;
        int e4 = (d4 + 7) % 10;

        return e1 * 1000 + e2 * 100 + e3 * 10 + e4;
    }

    public static int decrypt(int number) {
        int e1 = (number / 1000) % 10;
        int e2 = (number / 100) % 10;
        int e3 = (number / 10) % 10;
        int e4 = number % 10;

        int d1 = (e1 + 3) % 10;
        int d2 = (e2 + 3) % 10;
        int d3 = (e3 + 3) % 10;
        int d4 = (e4 + 3) % 10;

        return d1 * 1000 + d2 * 100 + d3 * 10 + d4;
    }
}

public class DataMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of data items: ");
        int size = scanner.nextInt();

        DataSecurity[] items = new DataSecurity[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter a 4-digit number for item " + (i + 1) + ": ");
            int inputData = scanner.nextInt();
            items[i] = new DataSecurity(inputData);
        }

        System.out.println("\nProcessing Data Values:");
        System.out.println("----------------------------------------");

        for (int i = 0; i < items.length; i++) {
            int original = items[i].getData();
            int encrypted = DataSecurity.encrypt(original);
            int decrypted = DataSecurity.decrypt(encrypted);

            System.out.printf("Original: %04d | Encrypted: %04d | Decrypted: %04d\n",
                              original, encrypted, decrypted);
        }

        scanner.close();
    }
}
