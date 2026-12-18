import java.util.Scanner;

class Cab {
        public double calculateFare(double distance) {
        return distance * 500.0;
    }


    public double calculateFare(double distance, double ratePerKm) {
        return distance * ratePerKm;
    }

       public double calculateFare(double distance, double ratePerKm, double waitingCharge) {
        return (distance * ratePerKm) + waitingCharge;
    }


    public double calculateFare(double distance, double ratePerKm, double waitingCharge, double discount) {
        return (distance * ratePerKm) + waitingCharge - discount;
    }
}

public class CabMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cab cab = new Cab();

        System.out.println("--- Cab Fare Receipts ---");

        System.out.println("Ride 1 - Enter Distance (km):");
        double dist1 = sc.nextDouble();
        System.out.println("Ride 1 (Base Fare Only): Rs." + cab.calculateFare(dist1));

        System.out.println("Ride 2 - Enter Distance (km):");
        double dist2 = sc.nextDouble();
        System.out.println("Ride 2 - Enter Rate per Km:");
        double rate2 = sc.nextDouble();
        System.out.println("Ride 2 (Distance & Rate): Rs." + cab.calculateFare(dist2, rate2));

        System.out.println("Ride 3 - Enter Distance (km):");
        double dist3 = sc.nextDouble();
        System.out.println("Ride 3 - Enter Rate per Km:");
        double rate3 = sc.nextDouble();
        System.out.println("Ride 3 - Enter Waiting Charge:");
        double waiting3 = sc.nextDouble();
        System.out.println("Ride 3 (With Waiting Charge): Rs." + cab.calculateFare(dist3, rate3, waiting3));

        System.out.println("Ride 4 - Enter Distance (km):");
        double dist4 = sc.nextDouble();
        System.out.println("Ride 4 - Enter Rate per Km:");
        double rate4 = sc.nextDouble();
        System.out.println("Ride 4 - Enter Waiting Charge:");
        double waiting4 = sc.nextDouble();
        System.out.println("Ride 4 - Enter Discount (Rs):");
        double discount4 = sc.nextDouble();
        System.out.println("Ride 4 (With Waiting Charge & Discount): Rs." + cab.calculateFare(dist4, rate4, waiting4, discount4));

        sc.close();
    }
}
