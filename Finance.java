import Industry.Expenses;
import Industry.AvailAmount;
import java.util.*;
public class Finance {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        double mac,raw,con,asset,lia,sales;
        System.out.println("--- Expenses ---");
        System.out.println("Enter Machineries :");
        mac=in.nextDouble();
        System.out.println("Enter RawMaterials :");
        raw=in.nextDouble();
        System.out.println("Enter Contigencies :");
        con=in.nextDouble();
        System.out.println("--- Avail Amount ---");
        System.out.println("Enter Assets :");
        asset=in.nextDouble();
        System.out.println("Enter liablities:");
        lia=in.nextDouble();
        System.out.println("Enter sales:");
        sales=in.nextDouble();
        Expenses internalExpenses = new Expenses(mac,raw,con);


        AvailAmount internalAmounts = new AvailAmount(asset,lia,sales);


        double totalExpenses = internalExpenses.getTotalExpenses();
        double totalIncome = internalAmounts.getTotalIncome();


        double profit = totalIncome - totalExpenses;

        System.out.println("--- Industry Financial Report ---");
        System.out.println("Total Income (Sales): Rs." + totalIncome);
        System.out.println("Total Expenses: Rs." + totalExpenses);
        System.out.println("---------------------------------");

        if (profit >= 0) {
            System.out.println("Net Profit Generated: Rs." + profit);
        } else {
            System.out.println("Net Loss Suffered: Rs." + Math.abs(profit));
        }
    }
}
