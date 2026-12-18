import java.util.*;

/**
 *  Employee Class
 * @author Dhamodhar Prasanna
 * @version 1.0
 * @since 13-08-2026
 */
class Employee {
    private int empid;
    private String name;
    private String department;
    private String designation;
    private double basicSalary;
    private double hra;
    private double da;
    private double grossPay;
    private double deduction;
    private double netPay;

    private static int employeeCount = 0;

    public Employee() {
        this.empid = 0;
        this.name = "";
        this.department = "";
        this.designation = "";
        this.basicSalary = 0.0;
        this.hra = 0.0;
        this.da = 0.0;
        this.grossPay = 0.0;
        this.deduction = 0.0;
        this.netPay = 0.0;
        employeeCount++;
    }

    public Employee(int empid, String name, String department, String designation,
                    double basicSalary, double hra, double da, double deduction) {
        this.empid = empid;
        this.name = name;
        this.department = department;
        this.designation = designation;
        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
        this.deduction = deduction;

        calculateGrossPay();
        calculateNetPay();

        employeeCount++;
    }

    public Employee(Employee emp) {
        this.empid = emp.empid;
        this.name = emp.name;
        this.department = emp.department;
        this.designation = emp.designation;
        this.basicSalary = emp.basicSalary;
        this.hra = emp.hra;
        this.da = emp.da;
        this.grossPay = emp.grossPay;
        this.deduction = emp.deduction;
        this.netPay = emp.netPay;

        employeeCount++;
    }

    public void calculateGrossPay() {
        this.grossPay = this.basicSalary + this.hra + this.da;
    }

    public void calculateNetPay() {
        calculateGrossPay();
        this.netPay = this.grossPay - this.deduction;
    }

    public void applyDeduction(double amount) {
        this.deduction += amount;
        calculateNetPay();
    }

    public double getNetPay() {
        calculateGrossPay();
        calculateNetPay();
        return this.netPay;
    }

    public static int getEmployeeCount() {
        return employeeCount;
    }

    public static double getTotalPayroll(Employee[] empArray) {
        double sum = 0;
        if (empArray != null) {
            for (int i = 0; i < empArray.length; i++) {
                if (empArray[i] != null) {
                    sum += empArray[i].getNetPay();
                }
            }
        }
        return sum;
    }

    public String getEmployeeDetails() {
        return "ID: " + empid + ", Name: " + name + ", Dept: " + department +
               ", Designation: " + designation + ", Net Pay: " + getNetPay();
    }
}

public class EmployeeMainEx3 {
    public static void main(String[] args) {
        Employee[] emp = new Employee[3];

        emp[0] = new Employee(101, "Karan", "CSE", "Faculty", 80000, 2000, 1000, 500);
        emp[1] = new Employee();
        emp[2] = new Employee(emp[0]);

        System.out.println("--- Employee Details ---");
        for (int i = 0; i < emp.length; i++) {
            if (emp[i] != null) {
                System.out.println(emp[i].getEmployeeDetails());
            }
        }

        System.out.println("\n--- Summary ---");
        int c = Employee.getEmployeeCount();
        System.out.println("Employee Count = " + c);
        System.out.println("Payroll = " + Employee.getTotalPayroll(emp));
    }
}
