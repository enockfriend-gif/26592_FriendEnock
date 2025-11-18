package enock26592.q6;

import java.time.LocalDate;

public class Deduction extends SalaryStructure {
    private double rssbDeduction;

    public Deduction(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String departmentName, String departmentHead,
                     String employeeName, String employeeID, double basicSalary,
                     LocalDate startDate, LocalDate endDate,
                     double allowances, double deductions,
                     double rssbDeduction) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead, employeeName, employeeID, basicSalary, startDate, endDate, allowances, deductions);
        if (rssbDeduction < 0) throw new Exception("RSSB Deduction must be >= 0.");
        this.rssbDeduction = rssbDeduction;
    }

    public double getRssbDeduction() { return rssbDeduction; }

    public void display() {
        super.display();
        System.out.println("RSSB Deduction: " + rssbDeduction);
    }
}
