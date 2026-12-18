class Vehicle {
    public void displaySpeed() {
        System.out.println("Vehicle speed varies");
    }
}

class Car extends Vehicle {
    @Override
    public void displaySpeed() {
        System.out.println("Car average speed is 80 km/hr");
    }
}

public class VehicleMain {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.displaySpeed();
    }
}
