import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

class Employee {
    int id;
    int salary;

    Employee(int i) {
        id = i;
    }

    int calculateSalary() {
        return 0;
    }

    String getType() {
        return "Employee";
    }
}

class RegularEmployee extends Employee {
    int hours;
    int rate;

    RegularEmployee(int i, int h, int r) {
        super(i);
        hours = h;
        rate = r;
    }

    int calculateSalary() {
        salary = hours * rate;
        return salary;
    }

    String getType() {
        return "Regular Employee";
    }
}

class ContractEmployee extends Employee {
    int duration;
    int monthlyPay;

    ContractEmployee(int i, int d, int pay) {
        super(i);
        duration = d;
        monthlyPay = pay;
    }

    int calculateSalary() {
        salary = duration * monthlyPay;
        return salary;
    }

    String getType() {
        return "Contract Employee";
    }
}

// ── Admin ─────────────────────────────────────────────────────────────────────
// Admin employees are assigned access permissions — salary is NOT calculated.
class Admin extends Employee {
    String accessLevel;         // "Full Access" | "Manager Access" | "Read-Only"
    boolean canManageEmployees;
    boolean canViewReports;
    boolean canEditPayroll;

    Admin(int i, String level) {
        super(i);
        accessLevel = level;

        if (level.equalsIgnoreCase("Full Access")) {
            canManageEmployees = true;
            canViewReports     = true;
            canEditPayroll     = true;
        } else if (level.equalsIgnoreCase("Manager Access")) {
            canManageEmployees = true;
            canViewReports     = true;
            canEditPayroll     = false;
        } else {                          // Read-Only
            canManageEmployees = false;
            canViewReports     = true;
            canEditPayroll     = false;
        }
    }

    // Salary not applicable for Admin
    int calculateSalary() {
        return -1;
    }

    String getType() {
        return "Admin";
    }

    void displayAccess() {
        System.out.println("Employee Type      : " + getType());
        System.out.println("Employee ID        : " + id);
        System.out.println("Access Level       : " + accessLevel);
        System.out.println("Manage Employees   : " + (canManageEmployees ? "Yes" : "No"));
        System.out.println("View Reports       : " + (canViewReports     ? "Yes" : "No"));
        System.out.println("Edit Payroll       : " + (canEditPayroll     ? "Yes" : "No"));
        System.out.println("--------------------------------");
    }

    void writeAccessToFile(BufferedWriter writer) throws IOException {
        writer.write("Employee Type      : " + getType());
        writer.newLine();
        writer.write("Employee ID        : " + id);
        writer.newLine();
        writer.write("Access Level       : " + accessLevel);
        writer.newLine();
        writer.write("Manage Employees   : " + (canManageEmployees ? "Yes" : "No"));
        writer.newLine();
        writer.write("View Reports       : " + (canViewReports     ? "Yes" : "No"));
        writer.newLine();
        writer.write("Edit Payroll       : " + (canEditPayroll     ? "Yes" : "No"));
        writer.newLine();
        writer.write("--------------------------------");
        writer.newLine();
    }
}

// ── ProjectEmployee ───────────────────────────────────────────────────────────
class ProjectEmployee extends Employee {
    int milestonesCompleted;
    int ratePerMilestone;

    ProjectEmployee(int i, int milestones, int rate) {
        super(i);
        milestonesCompleted = milestones;
        ratePerMilestone    = rate;
    }

    int calculateSalary() {
        salary = milestonesCompleted * ratePerMilestone;
        return salary;
    }

    String getType() {
        return "Project Employee";
    }
}

// ── InternEmployee ────────────────────────────────────────────────────────────
class InternEmployee extends Employee {
    int stipendPerMonth;
    int internshipMonths;

    InternEmployee(int i, int stipend, int months) {
        super(i);
        stipendPerMonth  = stipend;
        internshipMonths = months;
    }

    int calculateSalary() {
        salary = stipendPerMonth * internshipMonths;
        return salary;
    }

    String getType() {
        return "Intern Employee";
    }
}

class Payslip {
    int employeeId;
    int salary;
    int bonus;
    float deduction;
    String employeeType;

    Payslip(int id, int sal, String type) {
        employeeId   = id;
        salary       = sal;
        bonus        = 500;
        deduction    = 200.5f;
        employeeType = type;
    }

    void displayPayslip() {
        System.out.println("Employee Type : " + employeeType);
        System.out.println("Employee ID   : " + employeeId);
        System.out.println("Salary        : " + salary);
        System.out.println("Bonus         : " + bonus);
        System.out.println("Deduction     : " + deduction);
        System.out.println("Net Salary    : " + (salary + bonus - deduction));
        System.out.println("--------------------------------");
    }

    void writeToFile(BufferedWriter writer) throws IOException {
        writer.write("Employee Type : " + employeeType);
        writer.newLine();
        writer.write("Employee ID   : " + employeeId);
        writer.newLine();
        writer.write("Salary        : " + salary);
        writer.newLine();
        writer.write("Bonus         : " + bonus);
        writer.newLine();
        writer.write("Deduction     : " + deduction);
        writer.newLine();
        writer.write("Net Salary    : " + (salary + bonus - deduction));
        writer.newLine();
        writer.write("--------------------------------");
        writer.newLine();
    }
}

public class JavaApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employeeList = new ArrayList<>();
        ArrayList<Payslip>  payslipList  = new ArrayList<>();
        ArrayList<Admin>    adminList    = new ArrayList<>();

        // ── Regular Employee ──────────────────────────────────────────────────
        System.out.println("=== Enter Regular Employee Details ===");
        System.out.print("Enter ID: ");
        int rId = sc.nextInt();
        System.out.print("Enter Hours Worked: ");
        int hours = sc.nextInt();
        System.out.print("Enter Rate per Hour: ");
        int rate = sc.nextInt();

        RegularEmployee r = new RegularEmployee(rId, hours, rate);
        employeeList.add(r);
        Payslip p1 = new Payslip(rId, r.calculateSalary(), r.getType());
        payslipList.add(p1);
        System.out.println("\n--- Regular Employee Payslip ---");
        p1.displayPayslip();

        // ── Contract Employee ─────────────────────────────────────────────────
        System.out.println("\n=== Enter Contract Employee Details ===");
        System.out.print("Enter ID: ");
        int cId = sc.nextInt();
        System.out.print("Enter Duration (months): ");
        int duration = sc.nextInt();
        System.out.print("Enter Monthly Pay: ");
        int pay = sc.nextInt();

        ContractEmployee c = new ContractEmployee(cId, duration, pay);
        employeeList.add(c);
        Payslip p2 = new Payslip(cId, c.calculateSalary(), c.getType());
        payslipList.add(p2);
        System.out.println("\n--- Contract Employee Payslip ---");
        p2.displayPayslip();

        // ── Admin (Access Level — NO salary calculated) ───────────────────────
        System.out.println("\n=== Enter Admin Details ===");
        System.out.print("Enter ID: ");
        int aId = sc.nextInt();
        System.out.println("Select Access Level:");
        System.out.println("  1. Full Access");
        System.out.println("  2. Manager Access");
        System.out.println("  3. Read-Only");
        System.out.print("Enter choice (1/2/3): ");
        int accessChoice = sc.nextInt();
        String accessLevel;
        if (accessChoice == 1)      accessLevel = "Full Access";
        else if (accessChoice == 2) accessLevel = "Manager Access";
        else                        accessLevel = "Read-Only";

        Admin admin = new Admin(aId, accessLevel);
        employeeList.add(admin);
        adminList.add(admin);
        System.out.println("\n--- Admin Access Details ---");
        admin.displayAccess();

        // ── Project Employee ──────────────────────────────────────────────────
        System.out.println("\n=== Enter Project Employee Details ===");
        System.out.print("Enter ID: ");
        int pId = sc.nextInt();
        System.out.print("Enter Milestones Completed: ");
        int milestones = sc.nextInt();
        System.out.print("Enter Rate per Milestone: ");
        int milestoneRate = sc.nextInt();

        ProjectEmployee proj = new ProjectEmployee(pId, milestones, milestoneRate);
        employeeList.add(proj);
        Payslip p4 = new Payslip(pId, proj.calculateSalary(), proj.getType());
        payslipList.add(p4);
        System.out.println("\n--- Project Employee Payslip ---");
        p4.displayPayslip();

        // ── Intern Employee ───────────────────────────────────────────────────
        System.out.println("\n=== Enter Intern Employee Details ===");
        System.out.print("Enter ID: ");
        int iId = sc.nextInt();
        System.out.print("Enter Monthly Stipend: ");
        int stipend = sc.nextInt();
        System.out.print("Enter Internship Duration (months): ");
        int internMonths = sc.nextInt();

        InternEmployee intern = new InternEmployee(iId, stipend, internMonths);
        employeeList.add(intern);
        Payslip p5 = new Payslip(iId, intern.calculateSalary(), intern.getType());
        payslipList.add(p5);
        System.out.println("\n--- Intern Employee Payslip ---");
        p5.displayPayslip();

        // ── Write report file ─────────────────────────────────────────────────
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Payslip_Report.txt"))) {

            writer.write("===== PAYSLIP MANAGEMENT SYSTEM =====");
            writer.newLine();
            writer.newLine();

            writer.write("--- PAYSLIPS ---");
            writer.newLine();
            for (Payslip slip : payslipList) {
                slip.writeToFile(writer);
            }

            writer.newLine();
            writer.write("--- ADMIN ACCESS RECORDS ---");
            writer.newLine();
            for (Admin a : adminList) {
                a.writeAccessToFile(writer);
            }

            writer.newLine();
            writer.write("Total Employees Processed : " + employeeList.size());
            writer.newLine();
            writer.write("Total Regular Employees   : " +
                    employeeList.stream().filter(e -> e instanceof RegularEmployee).count());
            writer.newLine();
            writer.write("Total Contract Employees  : " +
                    employeeList.stream().filter(e -> e instanceof ContractEmployee).count());
            writer.newLine();
            writer.write("Total Admins              : " +
                    employeeList.stream().filter(e -> e instanceof Admin).count());
            writer.newLine();
            writer.write("Total Project Employees   : " +
                    employeeList.stream().filter(e -> e instanceof ProjectEmployee).count());
            writer.newLine();
            writer.write("Total Intern Employees    : " +
                    employeeList.stream().filter(e -> e instanceof InternEmployee).count());

            System.out.println("\nReport successfully saved to 'Payslip_Report.txt'");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        // ── Console summary ───────────────────────────────────────────────────
        System.out.println("\n===== EMPLOYEE SUMMARY =====");
        System.out.println("Total Employees      : " + employeeList.size());
        System.out.println("Regular Employees    : " +
                employeeList.stream().filter(e -> e instanceof RegularEmployee).count());
        System.out.println("Contract Employees   : " +
                employeeList.stream().filter(e -> e instanceof ContractEmployee).count());
        System.out.println("Admins               : " +
                employeeList.stream().filter(e -> e instanceof Admin).count());
        System.out.println("Project Employees    : " +
                employeeList.stream().filter(e -> e instanceof ProjectEmployee).count());
        System.out.println("Intern Employees     : " +
                employeeList.stream().filter(e -> e instanceof InternEmployee).count());

        sc.close();
    }
}
