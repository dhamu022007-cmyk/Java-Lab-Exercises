import java.util.Scanner;

/**
 * Complex Class
 * @author Dhamodhar Prasanna
 * @version 1.0
 * @since 13-08-2026
 */
class Complex {
    private double real;
    private double imaginary;

    public Complex(double real, double imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    public Complex addComplex(Complex other) {
        return new Complex(this.real + other.real, this.imaginary + other.imaginary);
    }

    public Complex subtractComplex(Complex other) {
        return new Complex(this.real - other.real, this.imaginary - other.imaginary);
    }

    public void display() {
        if (this.imaginary >= 0) {
            System.out.printf("%.2f + %.2fi\n", this.real, this.imaginary);
        } else {
            System.out.printf("%.2f - %.2fi\n", this.real, Math.abs(this.imaginary));
        }
    }
}

public class ComplexMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of complex numbers: ");
        int n = scanner.nextInt();

        Complex[] numbers = new Complex[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Complex Number " + (i + 1) + ":");
            System.out.print("Enter Real part: ");
            double r = scanner.nextDouble();
            System.out.print("Enter Imaginary part: ");
            double img = scanner.nextDouble();

            numbers[i] = new Complex(r, img);
        }

        System.out.println("\n============= Entered Complex Numbers =============");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i].display();
        }

        if (n >= 2) {
            System.out.println("\n============= Operations on First Two Numbers =============");

            Complex sum = numbers[0].addComplex(numbers[1]);
            System.out.print("Addition Result: ");
            sum.display();

            Complex diff = numbers[0].subtractComplex(numbers[1]);
            System.out.print("Subtraction Result: ");
            diff.display();
        }

        scanner.close();
    }
}
