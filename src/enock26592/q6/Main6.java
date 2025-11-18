package enock26592.q6;

import java.time.LocalDate;
import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "26592";

        try {
            System.out.println(STUDENT_ID + " - Enter Entity ID:");
            int id = sc.nextInt(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Organization Name:");
            String orgName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Org Code:");
            String orgCode = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter RSSB Number (8 digits):");
            String rssbNumber = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Contact Email:");
            String email = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Department Name:");
            String deptName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Department Head:");
            String deptHead = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Employee Name:");
            String empName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Employee ID:");
            String empID = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Basic Salary:");
            double basicSalary = sc.nextDouble(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Start Date (YYYY-MM-DD):");
            String startDateStr = sc.nextLine();
            LocalDate startDate = LocalDate.parse(startDateStr);

            System.out.println(STUDENT_ID + " - Enter End Date (YYYY-MM-DD):");
            String endDateStr = sc.nextLine();
            LocalDate endDate = LocalDate.parse(endDateStr);

            System.out.println(STUDENT_ID + " - Enter Allowances:");
            double allowances = sc.nextDouble();
            System.out.println(STUDENT_ID + " - Enter Deductions:");
            double deductions = sc.nextDouble();
            System.out.println(STUDENT_ID + " - Enter RSSB Deduction:");
            double rssbDeduction = sc.nextDouble();
            System.out.println(STUDENT_ID + " - Enter Transport Allowance:");
            double transportAllowance = sc.nextDouble(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Pay Date (YYYY-MM-DD):");
            String payDateStr = sc.nextLine();
            LocalDate payDate = LocalDate.parse(payDateStr);


            Payslip payslip = new Payslip(
                    id, orgName, orgCode, rssbNumber, email,
                    deptName, deptHead,
                    empName, empID, basicSalary,
                    startDate, endDate, allowances, deductions,
                    rssbDeduction, transportAllowance,
                    payDate
            );


            System.out.println("\n" + STUDENT_ID + " - ===DATA SDETAILS REVIEW===");
            payslip.generatePayslipWithStudentId(STUDENT_ID);
            System.out.println(STUDENT_ID + " - === END OF REPORT ===");

        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}