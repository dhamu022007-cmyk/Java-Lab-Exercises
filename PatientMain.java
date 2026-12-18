import java.util.Scanner;

// Base Patient Class
class Patient {
    private String name;
    private int age;
    private String disease;
    private double medicalBill;

    public Patient(String name, int age, String disease, double medicalBill) {
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.medicalBill = medicalBill;
    }

    public double getMedicalBill() {
        return medicalBill;
    }

    public double calculateBill() {
        return medicalBill;
    }

    public void displayBill() {
        System.out.println("--- BILL ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Total Bill: Rs." + calculateBill());
    }
}

// InPatient Subclass
class InPatient extends Patient {
    private int days;
    private int roomType; // 1: ICU, 2: General, 3: Separate Room

    public InPatient(String name, int age, String disease, double medicalBill, int days, int roomType) {
        super(name, age, disease, medicalBill);
        this.days = days;
        this.roomType = roomType;
    }

    private double getRoomRate() {
        switch (roomType) {
            case 1:
                return 7000.0; // ICU Ward
            case 2:
                return 500.0;  // General Ward
            case 3:
                return 1500.0; // Separate Room
            default:
                return 0.0;
        }
    }

    @Override
    public double calculateBill() {
        double roomCharges = days * getRoomRate();
        return getMedicalBill() + roomCharges;
    }
}

// OutPatient Subclass
class OutPatient extends Patient {
    private double consultantFee;

    public OutPatient(String name, int age, String disease, double medicalBill, double consultantFee) {
        super(name, age, disease, medicalBill);
        this.consultantFee = consultantFee;
    }

    @Override
    public double calculateBill() {
        return getMedicalBill() + consultantFee;
    }
}

// Main Driver Class
public class PatientMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // InPatient Input
        System.out.println("Enter InPatient Details:");
        System.out.print("Enter Name: ");
        String inName = sc.nextLine();

        System.out.print("Enter Age: ");
        int inAge = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter Disease: ");
        String inDisease = sc.nextLine();

        System.out.print("Enter Medical Bill: ");
        double inMedBill = sc.nextDouble();

        System.out.print("Enter Number of Days Admitted: ");
        int days = sc.nextInt();

        System.out.println("Select Room Type:");
        System.out.println("1. ICU Ward (Rs. 7000/day)");
        System.out.println("2. General Ward (Rs. 500/day)");
        System.out.println("3. Separate Room (Rs. 1500/day)");
        System.out.print("Enter choice (1-3): ");
        int roomType = sc.nextInt();
        sc.nextLine(); // Consume newline

        InPatient inPatient = new InPatient(inName, inAge, inDisease, inMedBill, days, roomType);

        // OutPatient Input
        System.out.println("\nEnter OutPatient Details:");
        System.out.print("Enter Name: ");
        String outName = sc.nextLine();

        System.out.print("Enter Age: ");
        int outAge = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter Disease: ");
        String outDisease = sc.nextLine();

        System.out.print("Enter Medical Bill: ");
        double outMedBill = sc.nextDouble();

        System.out.print("Enter Consultant Fee: ");
        double consultFee = sc.nextDouble();

        OutPatient outPatient = new OutPatient(outName, outAge, outDisease, outMedBill, consultFee);

        // Display Receipts
        System.out.println("\n================ Receipts ================");
        inPatient.displayBill();
        System.out.println();
        outPatient.displayBill();

        sc.close();
    }
}
