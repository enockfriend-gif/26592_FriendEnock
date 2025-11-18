package enock26592.q4;

public class Department extends Organization {
    private String deptName;
    private String manager;

    public Department(int id, String orgName, String address, String contactEmail,
                      String deptName, String manager) throws Exception {
        super(id, orgName, address, contactEmail);
        this.deptName = deptName;
        this.manager = manager;
    }

    public String getDeptName() { return deptName; }
    public String getManager() { return manager; }

    public void display() {
        super.display();
        System.out.println("Department: " + deptName + ", Manager: " + manager);
    }
}