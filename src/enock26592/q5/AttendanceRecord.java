package enock26592.q5;

import java.time.LocalDate;

public class AttendanceRecord extends ClassSession {
    private String status; // "Present" or "Absent"

    public AttendanceRecord(int id, String institutionName, String code, String address,
                            String departmentName, String departmentHead,
                            String courseName, String courseCode, int credits,
                            String instructorName, String email, String phone,
                            String studentName, String studentID, int age,
                            LocalDate sessionDate, String topic,
                            String status) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionDate, topic);
        if (!status.equalsIgnoreCase("Present") && !status.equalsIgnoreCase("Absent"))
            throw new Exception("Status must be Present or Absent.");
        this.status = status;
    }

    public String getStatus() { return status; }

    public void display() {
        super.display();
        System.out.println("Attendance Status: " + status);
    }
}