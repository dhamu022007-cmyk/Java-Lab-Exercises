import java.util.Scanner;

abstract class LibraryItem {
    private String itemId;
    private String title;
    private String author;

    LibraryItem(String itemId, String title, String author) {
        this.itemId = itemId;
        this.title = title;
        this.author = author;
    }

    public void displayItemDetails() {
        System.out.println("Item ID : " + itemId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
    }

    public abstract double calculateFine(int daysLate);
}

class Book extends LibraryItem {
    private final double FINE_RATE = 2.0;

    Book(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * FINE_RATE;
    }
}

class Magazine extends LibraryItem {
    private final double FINE_RATE = 5.0;

    Magazine(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * FINE_RATE;
    }
}

class DVD extends LibraryItem {
    private final double FINE_RATE = 10.0;

    DVD(String itemId, String title, String author) {
        super(itemId, title, author);
    }

    @Override
    public double calculateFine(int daysLate) {
        return daysLate * FINE_RATE;
    }
}

public class LibraryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Book
        System.out.println("Enter Book Details:");
        System.out.print("ID: ");
        String bId = sc.nextLine();
        System.out.print("Title: ");
        String bTitle = sc.nextLine();
        System.out.print("Author: ");
        String bAuthor = sc.nextLine();
        System.out.print("Days Late: ");
        int bDays = sc.nextInt();
        sc.nextLine();

        Book book = new Book(bId, bTitle, bAuthor);

        // Magazine
        System.out.println("\nEnter Magazine Details:");
        System.out.print("ID: ");
        String mId = sc.nextLine();
        System.out.print("Title: ");
        String mTitle = sc.nextLine();
        System.out.print("Author/Publisher: ");
        String mAuthor = sc.nextLine();
        System.out.print("Days Late: ");
        int mDays = sc.nextInt();
        sc.nextLine();

        Magazine magazine = new Magazine(mId, mTitle, mAuthor);

        // DVD
        System.out.println("\nEnter DVD Details:");
        System.out.print("ID: ");
        String dId = sc.nextLine();
        System.out.print("Title: ");
        String dTitle = sc.nextLine();
        System.out.print("Director/Creator: ");
        String dAuthor = sc.nextLine();
        System.out.print("Days Late: ");
        int dDays = sc.nextInt();

        DVD dvd = new DVD(dId, dTitle, dAuthor);

        // Display Details and Fines
        System.out.println("\n--- Library Item Receipts ---");

        System.out.println("\n[Book]");
        book.displayItemDetails();
        System.out.println("Fine Amount: Rs." + book.calculateFine(bDays));

        System.out.println("\n[Magazine]");
        magazine.displayItemDetails();
        System.out.println("Fine Amount: Rs." + magazine.calculateFine(mDays));

        System.out.println("\n[DVD]");
        dvd.displayItemDetails();
        System.out.println("Fine Amount: Rs." + dvd.calculateFine(dDays));

        sc.close();
    }
}
