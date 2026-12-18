import java.util.*;

/**
 * Bank Class
 * @author Dhamodhar Prasanna
 * @version 1.0
 * @since 13-08-2026
 */
class Bank {
    int accno;
    String name;
    double balance;
    static int totacc = 0;

    /**
     * Constructor to initialize a new bank account.
     * @param accno the account number
     * @param name the account holder name
     * @param balance the starting balance
     */
    Bank(int accno, String name, double balance) {
        this.accno = accno;
        this.name = name;
        this.balance = balance;
        totacc++;
    }

    /**
     * Displays all account information to the console terminal output screen.
     */
    void display() {
        System.out.println("ACC NO: " + accno + " | NAME: " + name + " | BALANCE: " + balance);
    }

    /**
     * Deposits a valid positive amount into the bank account balance.
     * @param amount the total money to deposit
     */
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: " + amount + " | New balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    /**
     * Withdraws money safely from the account checking for funds availability.
     * @param amount the total money to pull out
     */
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrew: " + amount + " | Remaining balance: " + balance);
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }
}

/**
 * Main class
 */
public class BankMain {

    /**
     * Default constructor for BankMain.
     */
    public BankMain() {
        // Keeps public class default constructor warnings clean
    }

    /**
     * Main method
     * @param args Main method starts
     */
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter no. of accounts: ");
        int n = in.nextInt();
        Bank[] arr = new Bank[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Account " + (i + 1) + ":");
            System.out.print("ACC NO: ");
            int accno = in.nextInt();

            in.nextLine(); // Consumes leftover newline

            System.out.print("NAME: ");
            String name = in.nextLine();

            System.out.print("BALANCE: ");
            double balance = in.nextDouble();

            arr[i] = new Bank(accno, name, balance);
        }

        int choice;
        do {
            System.out.println("\n1. Display all\n2. Search by account number\n3. Deposit\n4. Withdraw\n5. Exit");
            System.out.print("Enter your choice: ");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Total accounts: " + Bank.totacc);
                    for (Bank b : arr) {
                        b.display();
                    }
                    break;

                case 2:
                case 3:
                case 4:
                    System.out.print("Target accno: ");
                    int target = in.nextInt();
                    boolean found = false;

                    for (Bank b : arr) {
                        if (b.accno == target) {
                            found = true;

                            switch (choice) {
                                case 2:
                                    b.display();
                                    break;
                                case 3:
                                    System.out.print("Enter deposit amount: ");
                                    double depAmt = in.nextDouble();
                                    b.deposit(depAmt);
                                    break;
                                case 4:
                                    System.out.print("Enter withdraw amount: ");
                                    double withAmt = in.nextDouble();
                                    b.withdraw(withAmt);
                                    break;
                            }
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Account not found.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
                    break;
            }
        } while (choice != 5);

        in.close();
    }
}
