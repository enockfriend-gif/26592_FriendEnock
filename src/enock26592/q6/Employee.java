package enock26592.q6;

public class Employee extends Department {
    private String employeeName;
    private String employeeID;
    private double basicSalary;

    public Employee(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                    String departmentName, String departmentHead,
                    String employeeName, String employeeID, double basicSalary) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail, departmentName, departmentHead);
        if (basicSalary <= 0) throw new Exception("Salary must be > 0.");
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.basicSalary = basicSalary;
    }

    public String getEmployeeName() { return employeeName; }
    public String getEmployeeID() { return employeeID; }
    public double getBasicSalary() { return basicSalary; }

    public void display() {
        super.display();
        System.out.println("Employee: " + employeeName + ", ID: " + employeeID + ", Basic Salary: " + basicSalary);
    }
}
