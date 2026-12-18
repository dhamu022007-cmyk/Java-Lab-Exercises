import java.util.*;
class Employee
{
   private String empId;
   private String name;
   private String department;
   private double basicSalary;
   private Date doj;

   public Employee(String empId,String name,String department,double basicSalary,Date doj)
   {
      this.empId=empId;
      this.name=name;
      this.department=department;
      this.basicSalary=basicSalary;
      this.doj=doj;
   }
   public String getEmpId()
   {
      return empId;
   }
   public String getName()
   {
      return name;
   }
   public String getDepartment()
   {
      return department;
   }
   public double getBasicSalary()
   {
      return basicSalary;
   }
   public double calculateNetPay() {
        return basicSalary * 0.90;
    }

    public double calculateBonus() {
        return basicSalary * 0.05;
    }

    public void displayPaySlip() {
        System.out.println("\n---------- PAY SLIP ----------");
        System.out.println("ID          | " + empId );
        System.out.println("Name        | " + name);
        System.out.println("Department  | " + department);
        System.out.println("Basic Salary| Rs." + basicSalary);
        System.out.println("Net Pay     | Rs." + calculateNetPay());
        System.out.println("Bonus       | Rs." + calculateBonus());
        System.out.println("--------------------------------");
    }
}
class SalariedEmployee extends Employee {
    protected double monthlyAllowance;
    protected double hra;
    protected double da;

    public SalariedEmployee(String empId, String name, String department, double basicSalary, Date doj,double monthlyAllowance, double hra, double da) {
        super(empId, name, department, basicSalary, doj);
        this.monthlyAllowance = monthlyAllowance;
        this.hra = hra;
        this.da = da;
    }

    public double calculateGrossPay() {
        return getBasicSalary() + monthlyAllowance + hra + da;
    }

    @Override
    public double calculateNetPay() {
        double grossPay = calculateGrossPay();
        double deductions = grossPay * 0.12;
        return grossPay - deductions;
    }

    @Override
    public double calculateBonus() {
        return getBasicSalary() * 0.10;
    }
}
class Manager extends SalariedEmployee {
    private int teamSize;
    private double specialAllowance;

    public Manager(String empId, String name, String department, double basicSalary, Date doj,double monthlyAllowance, double hra, double da, int teamSize, double specialAllowance) {
        super(empId, name, department, basicSalary, doj, monthlyAllowance, hra, da);
        this.teamSize = teamSize;
        this.specialAllowance = specialAllowance;
    }

    @Override
    public double calculateGrossPay() {
        return super.calculateGrossPay() + specialAllowance;
    }

    @Override
    public double calculateNetPay() {
        double grossPay = calculateGrossPay();
        double deductions = grossPay * 0.15;
        return grossPay - deductions;
    }

    @Override
    public double calculateBonus() {
        return (getBasicSalary() * 0.15) + (teamSize * 50);
    }
}
class Developer extends SalariedEmployee {
    private String programmingLanguage;
    private double performanceRating;

    public Developer(String empId, String name, String department, double basicSalary, Date doj,
                     double monthlyAllowance, double hra, double da, String programmingLanguage, double performanceRating) {
        super(empId, name, department, basicSalary, doj, monthlyAllowance, hra, da);
        this.programmingLanguage = programmingLanguage;
        this.performanceRating = performanceRating;
    }

    @Override
    public double calculateNetPay() {
        return super.calculateNetPay();
    }

    @Override
    public double calculateBonus() {
        return getBasicSalary() * 0.10 * performanceRating;
    }
}

class Clerk extends SalariedEmployee {
    private double filingAllowance;
    private int otHours;
    private double otRate;

    public Clerk(String empId, String name, String department, double basicSalary, Date doj,
                 double monthlyAllowance, double hra, double da, double filingAllowance, int otHours, double otRate) {
        super(empId, name, department, basicSalary, doj, monthlyAllowance, hra, da);
        this.filingAllowance = filingAllowance;
        this.otHours = otHours;
        this.otRate = otRate;
    }

    @Override
    public double calculateGrossPay() {
        double overtimePay = otHours * otRate;
        return super.calculateGrossPay() + filingAllowance + overtimePay;
    }

    @Override
    public double calculateNetPay() {
        return calculateGrossPay() - (calculateGrossPay() * 0.10);
    }

    @Override
    public double calculateBonus() {
        return getBasicSalary() * 0.08;
    }
}

public class EmployeeMainEx4 {
    public static void main(String[] args) {
        Date today = new Date();
        Manager m = new Manager("M001", "Ram", "Management", 60000, today, 10000, 3000, 3000, 20, 1200);
        Developer d = new Developer("D102", "Babu", "Software", 30000, today,5000 , 500, 500, "Java", 3.5);
        Clerk c = new Clerk("C205", "Ravi", "Management", 15000, today, 2500, 250, 750, 750, 10, 25.0);

        System.out.println("=== FINAL PAYSLIPS ===");
        m.displayPaySlip();
        d.displayPaySlip();
        c.displayPaySlip();
    }
}
