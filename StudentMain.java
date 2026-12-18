import java.util.Scanner;

/**
 * Sudent Class
 * @author Dhamodhar Prasanna
 * @version 1.0
 * @since 13-08-2026
 */

class Student {
    int rollNo;
    String name;
    int[] marks;

    public Student(int rollNo, String name, int[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public static int calculateTotal(int[] studentMarks) {
        int total = 0;
        for (int i = 0; i < studentMarks.length; i++) {
            total += studentMarks[i];
        }
        return total;
    }

    public void displayAverageAndGrade() {
        int total = calculateTotal(this.marks);
        double average = total / (double) this.marks.length;

        char grade;
        if (average >= 90) {
            grade = 'A';
        } else if (average >= 75) {
            grade = 'B';
        } else if (average >= 50) {
            grade = 'C';
        } else {
            grade = 'R';
        }

        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Mark: %.2f\n", average);
        System.out.println("Grade: " + grade);
        System.out.println("---------------------------------------");
    }
}

public class StudentMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = scanner.nextInt();

        Student[] students = new Student[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("Enter Roll Number: ");
            int rollNo = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            int[] subjectMarks = new int[3];
            for (int j = 0; j < 3; j++) {
                System.out.print("Enter Marks for Subject " + (j + 1) + ": ");
                subjectMarks[j] = scanner.nextInt();
            }

            students[i] = new Student(rollNo, name, subjectMarks);
        }

        System.out.println("\n============= Student Records =============");
        for (int i = 0; i < students.length; i++) {
            students[i].displayAverageAndGrade();
        }

        scanner.close();
    }
}
