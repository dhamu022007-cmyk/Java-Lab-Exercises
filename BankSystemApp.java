import java.util.Scanner;

interface BankAccount {
    void deposit(double amount);
    void withdraw(double amount);
}

class SavingsAccount implements BankAccount {
    private double balance;
    private final double MIN_BALANCE = 500.0;

    SavingsAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs." + amount + " to Savings Account.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
        System.out.println("Current Balance: Rs." + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (balance - amount < MIN_BALANCE) {
            System.out.println("Withdrawal failed! Minimum balance of Rs." + MIN_BALANCE + " must be maintained.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn Rs." + amount + " from Savings Account.");
        }
        System.out.println("Current Balance: Rs." + balance);
    }
}

class CurrentAccount implements BankAccount {
    private double balance;
    private final double OVERDRAFT_LIMIT = 5000.0;

    CurrentAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited Rs." + amount + " to Current Account.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
        System.out.println("Current Balance: Rs." + balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else if (balance - amount < -OVERDRAFT_LIMIT) {
            System.out.println("Withdrawal failed! Overdraft limit of Rs." + OVERDRAFT_LIMIT + " exceeded.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn Rs." + amount + " from Current Account.");
        }
        System.out.println("Current Balance: Rs." + balance);
    }
}

public class BankSystemApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Savings Account ---");
        System.out.print("Enter initial balance: ");
        SavingsAccount sa = new SavingsAccount(sc.nextDouble());

        System.out.print("Enter deposit amount: ");
        sa.deposit(sc.nextDouble());

        System.out.print("Enter withdrawal amount: ");
        sa.withdraw(sc.nextDouble());

        System.out.println("\n--- Current Account ---");
        System.out.print("Enter initial balance: ");
        CurrentAccount ca = new CurrentAccount(sc.nextDouble());

        System.out.print("Enter deposit amount: ");
        ca.deposit(sc.nextDouble());

        System.out.print("Enter withdrawal amount: ");
        ca.withdraw(sc.nextDouble());

        sc.close();
    }
}
