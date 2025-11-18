package enock26592.q6;

import java.time.LocalDate;

public class Allowance extends Deduction {
    private double transportAllowance;

    public Allowance(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                     String departmentName, String departmentHead,
                     String employeeName, String employeeID, double basicSalary,
                     LocalDate startDate, LocalDate endDate,
                     double allowances, double deductions,
                     double rssbDeduction, double transportAllowance) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead,
                employeeName, employeeID, basicSalary, startDate, endDate, allowances, deductions, rssbDeduction);
        if (transportAllowance < 0) throw new Exception("Transport Allowance must be >= 0.");
        this.transportAllowance = transportAllowance;
    }

    public double getTransportAllowance() { return transportAllowance; }

    public void display() {
        super.display();
        System.out.println("Transport Allowance: " + transportAllowance);
    }
}

