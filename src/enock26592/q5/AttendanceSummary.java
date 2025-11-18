package enock26592.q5;

import java.time.LocalDate;

public final class AttendanceSummary extends LeaveRequest {
    private LocalDate reportDate;
    private int totalPresent;
    private int totalAbsent;
    private double attendancePercentage;

    public AttendanceSummary(int id, String institutionName, String code, String address,
                             String departmentName, String departmentHead,
                             String courseName, String courseCode, int credits,
                             String instructorName, String email, String phone,
                             String studentName, String studentID, int age,
                             LocalDate sessionDate, String topic,
                             String status, LocalDate requestDate, String reason, boolean approved,
                             LocalDate reportDate, int totalPresent, int totalAbsent) throws Exception {
        super(id, institutionName, code, address, departmentName, departmentHead,
                courseName, courseCode, credits, instructorName, email, phone,
                studentName, studentID, age, sessionDate, topic, status,
                requestDate, reason, approved);
        this.reportDate = reportDate;
        this.totalPresent = totalPresent;
        this.totalAbsent = totalAbsent;
        this.attendancePercentage = generateSummary();
    }

    public double generateSummary() {
        int totalSessions = totalPresent + totalAbsent;
        return totalSessions == 0 ? 0 : (totalPresent * 100.0) / totalSessions;
    }

    public LocalDate getReportDate() { return reportDate; }
    public int getTotalPresent() { return totalPresent; }
    public int getTotalAbsent() { return totalAbsent; }
    public double getAttendancePercentage() { return attendancePercentage; }

    public void display() {
        super.display();
        System.out.println("Attendance Summary Date: " + reportDate);
        System.out.println("Total Present: " + totalPresent + ", Total Absent: " + totalAbsent);
        System.out.println("Attendance Percentage: " + attendancePercentage + "%");
    }
}