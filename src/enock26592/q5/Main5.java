package enock26592.q5;

import java.time.LocalDate;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "26592";

        try {

            System.out.println(STUDENT_ID + " - Enter Entity ID: ");
            int id = sc.nextInt(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Institution Name: ");
            String instName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Institution Code: ");
            String code = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Address: ");
            String address = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Department Name: ");
            String deptName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Department Head: ");
            String deptHead = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Course Name: ");
            String courseName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Course Code: ");
            String courseCode = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Credits: ");
            int credits = sc.nextInt(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Instructor Name: ");
            String instructorName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Instructor Email: ");
            String email = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Instructor Phone (10 digits): ");
            String phone = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Student Name: ");
            String studentName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Student ID: ");
            String studentID = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Age: ");
            int age = sc.nextInt(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Session Topic: ");
            String topic = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Session Date (YYYY-MM-DD): ");
            String sessionDateStr = sc.nextLine();
            LocalDate sessionDate = LocalDate.parse(sessionDateStr);

            System.out.println(STUDENT_ID + " - Enter Attendance Status (Present/Absent): ");
            String status = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Leave Request Date (YYYY-MM-DD): ");
            String requestDateStr = sc.nextLine();
            LocalDate requestDate = LocalDate.parse(requestDateStr);

            System.out.println(STUDENT_ID + " - Enter Leave Reason: ");
            String reason = sc.nextLine();
            System.out.println(STUDENT_ID + " - Leave Approved? (true/false): ");
            boolean approved = sc.nextBoolean(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Total Present: ");
            int totalPresent = sc.nextInt();
            System.out.println(STUDENT_ID + " - Enter Total Absent: ");
            int totalAbsent = sc.nextInt(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Report Date (YYYY-MM-DD): ");
            String reportDateStr = sc.nextLine();
            LocalDate reportDate = LocalDate.parse(reportDateStr);


            AttendanceSummary summary = new AttendanceSummary(
                    id, instName, code, address, deptName, deptHead,
                    courseName, courseCode, credits,
                    instructorName, email, phone,
                    studentName, studentID, age,
                    sessionDate, topic, status,
                    requestDate, reason, approved,
                    reportDate, totalPresent, totalAbsent
            );


            System.out.println("\n" + STUDENT_ID + " - === Data INSERTED TO SYSTEM ===");
            displayWithStudentId(summary, STUDENT_ID);

        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }


    public static void displayWithStudentId(AttendanceSummary summary, String studentId) {
        System.out.println(studentId + " - Entity ID: " + summary.getId());
        System.out.println(studentId + " - Created Date: " + summary.getCreatedDate());
        System.out.println(studentId + " - Updated Date: " + summary.getUpdatedDate());
        System.out.println(studentId + " - Institution Name: " + summary.getInstitutionName());
        System.out.println(studentId + " - Institution Code: " + summary.getCode());
        System.out.println(studentId + " - Address: " + summary.getAddress());
        System.out.println(studentId + " - Department Name: " + summary.getDepartmentName());
        System.out.println(studentId + " - Department Head: " + summary.getDepartmentHead());
        System.out.println(studentId + " - Course Name: " + summary.getCourseName());
        System.out.println(studentId + " - Course Code: " + summary.getCourseCode());
        System.out.println(studentId + " - Credits: " + summary.getCredits());
        System.out.println(studentId + " - Instructor Name: " + summary.getInstructorName());
        System.out.println(studentId + " - Instructor Email: " + summary.getEmail());
        System.out.println(studentId + " - Instructor Phone: " + summary.getPhone());
        System.out.println(studentId + " - Student Name: " + summary.getStudentName());
        System.out.println(studentId + " - Student ID: " + summary.getStudentID());
        System.out.println(studentId + " - Age: " + summary.getAge());
        System.out.println(studentId + " - Class Session Topic: " + summary.getTopic());
        System.out.println(studentId + " - Session Date: " + summary.getSessionDate());
        System.out.println(studentId + " - Attendance Status: " + summary.getStatus());
        System.out.println(studentId + " - Leave Request Date: " + summary.getRequestDate());
        System.out.println(studentId + " - Leave Reason: " + summary.getReason());
        System.out.println(studentId + " - Leave Approved: " + summary.isApproved());
        System.out.println(studentId + " - Report Date: " + summary.getReportDate());
        System.out.println(studentId + " - Total Present: " + summary.getTotalPresent());
        System.out.println(studentId + " - Total Absent: " + summary.getTotalAbsent());
        System.out.println(studentId + " - Attendance Percentage: " + summary.getAttendancePercentage() + "%");
    }
}