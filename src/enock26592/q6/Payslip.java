package enock26592.q6;

import java.time.LocalDate;

public final class Payslip extends Payroll {
    private LocalDate payDate;
    private double netSalary;

    public Payslip(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                   String departmentName, String departmentHead,
                   String employeeName, String employeeID, double basicSalary,
                   LocalDate startDate, LocalDate endDate,
                   double allowances, double deductions,
                   double rssbDeduction, double transportAllowance,
                   LocalDate payDate) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead,
                employeeName, employeeID, basicSalary, startDate, endDate, allowances, deductions, rssbDeduction, transportAllowance);
        this.payDate = payDate;
        this.netSalary = getGrossSalary();
    }

    // Method that supports student ID concatenation for output rule
    public void generatePayslipWithStudentId(String studentId) {
        System.out.println(studentId + " - Entity ID: " + getId());
        System.out.println(studentId + " - Created Date: " + getCreatedDate());
        System.out.println(studentId + " - Updated Date: " + getUpdatedDate());
        System.out.println(studentId + " - Organization: " + getOrgName());
        System.out.println(studentId + " - Organization Code: " + getOrgCode());
        System.out.println(studentId + " - RSSB Number: " + getRssbNumber());
        System.out.println(studentId + " - Contact Email: " + getContactEmail());
        System.out.println(studentId + " - Department: " + getDepartmentName());
        System.out.println(studentId + " - Department Head: " + getDepartmentHead());
        System.out.println(studentId + " - Employee Name: " + getEmployeeName());
        System.out.println(studentId + " - Employee ID: " + getEmployeeID());
        System.out.println(studentId + " - Basic Salary: " + getBasicSalary());
        System.out.println(studentId + " - Payroll Start Date: " + getStartDate());
        System.out.println(studentId + " - Payroll End Date: " + getEndDate());
        System.out.println(studentId + " - Allowances: " + getAllowances());
        System.out.println(studentId + " - Deductions: " + getDeductions());
        System.out.println(studentId + " - RSSB Deduction: " + getRssbDeduction());
        System.out.println(studentId + " - Transport Allowance: " + getTransportAllowance());
        System.out.println(studentId + " - Gross Salary: " + getGrossSalary());
        System.out.println(studentId + " - Pay Date: " + payDate);
        System.out.println(studentId + " - Net Salary: " + netSalary);
    }

    // Original method (kept for compatibility)
    public void generatePayslip() {
        System.out.println("=== PAYSLIP ===");
        display();
        System.out.println("Pay Date: " + payDate);
        System.out.println("Net Salary: " + netSalary);
    }

    // Getters only for Payslip-specific fields
    public LocalDate getPayDate() {
        return payDate;
    }

    public double getNetSalary() {
        return netSalary;
    }
}
