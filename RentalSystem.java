class Vehicle {
    private int days;

    public Vehicle(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }

    public double calculateRent() {
        return 0.0;
    }
}

class Car extends Vehicle {
    private static final double CAR_RATE_PER_DAY = 2000.0;

    public Car(int days) {
        super(days);
    }

    @Override
    public double calculateRent() {
        return getDays() * CAR_RATE_PER_DAY;
    }
}

class Bike extends Vehicle {
    private static final double BIKE_RATE_PER_DAY = 500.0;

    public Bike(int days) {
        super(days);
    }

    @Override
    public double calculateRent() {
        return getDays() * BIKE_RATE_PER_DAY;
    }
}

class Truck extends Vehicle {
    private static final double TRUCK_RATE_PER_DAY = 5000.0;

    public Truck(int days) {
        super(days);
    }

    @Override
    public double calculateRent() {
        return getDays() * TRUCK_RATE_PER_DAY;
    }
}

public class RentalSystem {
    public static void main(String[] args) {
        Vehicle myVehicle;

        System.out.println("--- Vehicle Rent ---");

        myVehicle = new Car(5);
        System.out.println("Car Rental Amount for 5 days: Rs." + myVehicle.calculateRent());

        myVehicle = new Bike(3);
        System.out.println("Bike Rental Amount for 3 days: Rs." + myVehicle.calculateRent());

        myVehicle = new Truck(2);
        System.out.println("Truck Rental Amount for 2 days: Rs." + myVehicle.calculateRent());
    }
}
