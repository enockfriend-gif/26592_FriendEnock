package enock26592.q5;

public class Instructor extends Course {
    private String instructorName;
    private String email;
    private String phone;

    public Instructor(int id, String institutionName, String code, String address,
                      String departmentName, String departmentHead,
                      String courseName, String courseCode, int credits,
                      String instructorName, String email, String phone) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead, courseName, courseCode, credits);
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new Exception("Invalid email.");
        if (phone == null || !phone.matches("\\d{10}")) throw new Exception("Phone must be 10 digits.");
        this.instructorName = instructorName;
        this.email = email;
        this.phone = phone;
    }

    public String getInstructorName() { return instructorName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }

    public void display() {
        super.display();
        System.out.println("Instructor: " + instructorName + ", Email: " + email + ", Phone: " + phone);
    }
}