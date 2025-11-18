package enock26592.q6;

import java.time.LocalDate;

public class SalaryStructure extends PayrollPeriod {
    private double allowances;
    private double deductions;

    public SalaryStructure(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                           String departmentName, String departmentHead,
                           String employeeName, String employeeID, double basicSalary,
                           LocalDate startDate, LocalDate endDate,
                           double allowances, double deductions) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead, employeeName, employeeID, basicSalary, startDate, endDate);
        if (allowances < 0 || deductions < 0) throw new Exception("Allowances/Deductions must be >= 0.");
        this.allowances = allowances;
        this.deductions = deductions;
    }

    public double getAllowances() { return allowances; }
    public double getDeductions() { return deductions; }

    public void display() {
        super.display();
        System.out.println("Allowances: " + allowances + ", Deductions: " + deductions);
    }
}
