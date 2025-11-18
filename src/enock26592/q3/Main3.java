package enock26592.q3;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "26592";

        try {
            // Collect all input data with student ID concatenation
            System.out.println(STUDENT_ID + " - Enter Entity ID: ");
            int id = sc.nextInt(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Tax Authority Name: ");
            String authority = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Region: ");
            String region = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Authority Email: ");
            String email = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Tax Category Name: ");
            String category = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Tax Rate (e.g., 0.15): ");
            double rate = sc.nextDouble(); sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Tax Category Code: ");
            String code = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Taxpayer Name: ");
            String taxpayerName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Taxpayer TIN (9 digits): ");
            String tin = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Address: ");
            String address = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Employer Name: ");
            String employerName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Employer TIN (9 digits): ");
            String employerTIN = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Employer Contact (10 digits): ");
            String contact = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Employee Name: ");
            String employeeName = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Employee Salary: ");
            double salary = sc.nextDouble(); sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Employee TIN (9 digits): ");
            String employeeTIN = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Declaration Month: ");
            String declarationMonth = sc.nextLine();
            System.out.println(STUDENT_ID + " - Enter Total Income: ");
            double totalIncome = sc.nextDouble(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Assessment Date (YYYY-MM-DD): ");
            String assessmentDateStr = sc.nextLine();
            LocalDate assessmentDate = LocalDate.parse(assessmentDateStr);

            System.out.println(STUDENT_ID + " - Enter Assessed Tax: ");
            double assessedTax = sc.nextDouble(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Payment Date (YYYY-MM-DD): ");
            String paymentDateStr = sc.nextLine();
            LocalDate paymentDate = LocalDate.parse(paymentDateStr);

            System.out.println(STUDENT_ID + " - Enter Payment Amount: ");
            double paymentAmount = sc.nextDouble(); sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Receipt Number: ");
            String receiptNo = sc.nextLine();

            // Create TaxRecord object
            TaxRecord record = new TaxRecord(
                    id, authority, region, email,
                    category, rate, code,
                    tin, taxpayerName, address,
                    employerName, employerTIN, contact,
                    employeeName, salary, employeeTIN,
                    declarationMonth, totalIncome,
                    assessmentDate, assessedTax,
                    paymentDate, paymentAmount,
                    receiptNo
            );


            System.out.println(STUDENT_ID + " - ");
            System.out.println(STUDENT_ID + " - === TAX ADMINISTRATION DATA ===");
            System.out.println(STUDENT_ID + " - Entity ID: " + record.getId());
            System.out.println(STUDENT_ID + " - Created Date: " + record.getCreatedDate());
            System.out.println(STUDENT_ID + " - Updated Date: " + record.getUpdatedDate());
            System.out.println(STUDENT_ID + " - Tax Authority Name: " + authority);
            System.out.println(STUDENT_ID + " - Region: " + region);
            System.out.println(STUDENT_ID + " - Authority Email: " + email);
            System.out.println(STUDENT_ID + " - Tax Category Name: " + category);
            System.out.println(STUDENT_ID + " - Tax Rate: " + rate);
            System.out.println(STUDENT_ID + " - Tax Category Code: " + code);
            System.out.println(STUDENT_ID + " - Taxpayer Name: " + taxpayerName);
            System.out.println(STUDENT_ID + " - Taxpayer TIN: " + tin);
            System.out.println(STUDENT_ID + " - Address: " + address);
            System.out.println(STUDENT_ID + " - Employer Name: " + employerName);
            System.out.println(STUDENT_ID + " - Employer TIN: " + employerTIN);
            System.out.println(STUDENT_ID + " - Employer Contact: " + contact);
            System.out.println(STUDENT_ID + " - Employee Name: " + employeeName);
            System.out.println(STUDENT_ID + " - Employee Salary: " + salary);
            System.out.println(STUDENT_ID + " - Employee TIN: " + employeeTIN);
            System.out.println(STUDENT_ID + " - Declaration Month: " + declarationMonth);
            System.out.println(STUDENT_ID + " - Total Income: " + totalIncome);
            System.out.println(STUDENT_ID + " - Assessment Date: " + assessmentDate);
            System.out.println(STUDENT_ID + " - Assessed Tax: " + assessedTax);
            System.out.println(STUDENT_ID + " - Payment Date: " + paymentDate);
            System.out.println(STUDENT_ID + " - Payment Amount: " + paymentAmount);
            System.out.println(STUDENT_ID + " - Receipt Number: " + receiptNo);
            System.out.println(STUDENT_ID + " - Total Tax Payable: " + record.computeTax());
            System.out.println(STUDENT_ID + " - ");
            System.out.println(STUDENT_ID + " - === END OF TAX REPORT ===");

        } catch (TaxDataException e) {
            System.out.println(STUDENT_ID + " - Tax Data Error: " + e.getMessage());
        } catch (DateTimeParseException e) {
            System.out.println(STUDENT_ID + " - Error: Invalid date format. Please use YYYY-MM-DD format.");
        } catch (InputMismatchException e) {
            System.out.println(STUDENT_ID + " - Error: Please enter a valid number.");
            sc.nextLine(); // Clear invalid input
        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Unexpected Error: " + e.getMessage());
        } finally {
            if (sc != null) {
                sc.close();
                System.out.println(STUDENT_ID + " - Scanner closed successfully");
            }
        }
    }
}