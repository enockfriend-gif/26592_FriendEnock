package enock26592.q6;

public class Department extends Organization {
    private String departmentName;
    private String departmentHead;

    public Department(int id, String orgName, String orgCode, String rssbNumber, String contactEmail,
                      String departmentName, String departmentHead) throws Exception {
        super(id, orgName, orgCode, rssbNumber, contactEmail);
        this.departmentName = departmentName;
        this.departmentHead = departmentHead;
    }

    public String getDepartmentName() { return departmentName; }
    public String getDepartmentHead() { return departmentHead; }

    public void display() {
        super.display();
        System.out.println("Department: " + departmentName + ", Head: " + departmentHead);
    }
}



