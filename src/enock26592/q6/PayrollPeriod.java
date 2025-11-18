package enock26592.q6;

import java.time.LocalDate;

public class PayrollPeriod extends Employee {
    private LocalDate startDate;
    private LocalDate endDate;

    public PayrollPeriod(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                         String departmentName, String departmentHead,
                         String employeeName, String employeeID, double basicSalary,
                         LocalDate startDate, LocalDate endDate) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead, employeeName, employeeID, basicSalary);
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }

    public void display() {
        super.display();
        System.out.println("Payroll Period: From " + startDate + " to " + endDate);
    }
}
