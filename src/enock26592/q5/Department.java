package enock26592.q5;

public class Department extends Institution {
    private String departmentName;
    private String departmentHead;

    public Department(int id, String institutionName, String code, String address,
                      String departmentName, String departmentHead) throws Exception {
        super(id, institutionName, code, address);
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