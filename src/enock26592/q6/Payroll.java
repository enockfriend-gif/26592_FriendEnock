package enock26592.q6;

import java.time.LocalDate;

public class Payroll extends Allowance {
    private double grossSalary;

    public Payroll(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String departmentName, String departmentHead,
                   String employeeName, String employeeID, double basicSalary,
                   LocalDate startDate, LocalDate endDate,
                   double allowances, double deductions,
                   double rssbDeduction, double transportAllowance) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead,
                employeeName, employeeID, basicSalary, startDate, endDate, allowances, deductions, rssbDeduction, transportAllowance);
        this.grossSalary = getBasicSalary() + getAllowances() + getTransportAllowance() - getDeductions() - getRssbDeduction();
    }

    public double getGrossSalary() { return grossSalary; }

    public void display() {
        super.display();
        System.out.println("Gross Salary: " + grossSalary);
    }
}

