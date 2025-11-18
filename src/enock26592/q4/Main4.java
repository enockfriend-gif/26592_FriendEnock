package enock26592.q4;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "26592";

        try {
            // Collect all input data with student ID concatenation and exception handling
            int id = getValidEntityId(sc, STUDENT_ID);

            System.out.println(STUDENT_ID + " - Enter Organization Name: ");
            String orgName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Address: ");
            String address = sc.nextLine();

            String email = getValidEmail(sc, STUDENT_ID);

            System.out.println(STUDENT_ID + " - Enter Department Name: ");
            String deptName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Manager Name: ");
            String manager = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Supplier Name: ");
            String supplierName = sc.nextLine();

            String supplierTIN = getValidSupplierTIN(sc, STUDENT_ID);

            String contact = getValidContact(sc, STUDENT_ID);

            System.out.println(STUDENT_ID + " - Enter Product Name: ");
            String productName = sc.nextLine();

            int quantity = getValidQuantity(sc, STUDENT_ID);
            double unitPrice = getValidUnitPrice(sc, STUDENT_ID);

            System.out.println(STUDENT_ID + " - Enter Purchase Order Number: ");
            String orderNumber = sc.nextLine();

            LocalDate orderDate = getValidDate(sc, STUDENT_ID, "Order Date (YYYY-MM-DD): ");

            LocalDate deliveryDate = getValidDate(sc, STUDENT_ID, "Delivery Date (YYYY-MM-DD): ");

            System.out.println(STUDENT_ID + " - Enter Delivery Status: ");
            String deliveryStatus = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Inspector Name: ");
            String inspectorName = sc.nextLine();

            boolean passed = getValidBoolean(sc, STUDENT_ID, "Did Inspection Pass? (true/false): ");

            System.out.println(STUDENT_ID + " - Enter Invoice Number: ");
            String invoiceNumber = sc.nextLine();

            LocalDate invoiceDate = getValidDate(sc, STUDENT_ID, "Invoice Date (YYYY-MM-DD): ");

            // Create ProcurementReport object
            ProcurementReport report = new ProcurementReport(
                    id, orgName, address, email, deptName, manager,
                    supplierName, supplierTIN, contact, productName, quantity, unitPrice,
                    orderNumber, orderDate, deliveryDate, deliveryStatus,
                    inspectorName, passed, invoiceNumber, invoiceDate
            );

            // Display all inserted data with student ID concatenation on EVERY LINE
            displayAllData(report, STUDENT_ID);

        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - Error: " + e.getMessage());
            if (e.getCause() != null) {
                System.out.println(STUDENT_ID + " - Cause: " + e.getCause().getMessage());
            }
        } finally {
            if (sc != null) {
                sc.close();
                System.out.println(STUDENT_ID + " - Scanner closed successfully");
            }
        }
    }

    // Validation methods with proper exception handling
    private static int getValidEntityId(Scanner sc, String studentId) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter Entity ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                if (id <= 0) {
                    throw new IllegalArgumentException("Entity ID must be greater than 0.");
                }
                return id;
            } catch (InputMismatchException e) {
                System.out.println(studentId + " - Error: Please enter a valid integer for Entity ID.");
                sc.nextLine(); // Clear invalid input
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    private static String getValidEmail(Scanner sc, String studentId) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter Contact Email: ");
                String email = sc.nextLine();
                if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
                    throw new IllegalArgumentException("Invalid email address format.");
                }
                return email;
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    private static String getValidSupplierTIN(Scanner sc, String studentId) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter Supplier TIN: ");
                String supplierTIN = sc.nextLine();
                if (supplierTIN == null || supplierTIN.length() < 3) {
                    throw new IllegalArgumentException("Supplier TIN must be at least 3 characters.");
                }
                return supplierTIN;
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    private static String getValidContact(Scanner sc, String studentId) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter Supplier Contact: ");
                String contact = sc.nextLine();
                if (contact == null || contact.trim().isEmpty()) {
                    throw new IllegalArgumentException("Supplier contact cannot be empty.");
                }
                return contact;
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    private static int getValidQuantity(Scanner sc, String studentId) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter Quantity: ");
                int quantity = sc.nextInt();
                sc.nextLine();
                if (quantity <= 0) {
                    throw new IllegalArgumentException("Quantity must be greater than 0.");
                }
                return quantity;
            } catch (InputMismatchException e) {
                System.out.println(studentId + " - Error: Please enter a valid integer for Quantity.");
                sc.nextLine(); // Clear invalid input
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    private static double getValidUnitPrice(Scanner sc, String studentId) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter Unit Price: ");
                double unitPrice = sc.nextDouble();
                sc.nextLine();
                if (unitPrice <= 0) {
                    throw new IllegalArgumentException("Unit Price must be greater than 0.");
                }
                return unitPrice;
            } catch (InputMismatchException e) {
                System.out.println(studentId + " - Error: Please enter a valid number for Unit Price.");
                sc.nextLine(); // Clear invalid input
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    private static LocalDate getValidDate(Scanner sc, String studentId, String prompt) {
        while (true) {
            try {
                System.out.println(studentId + " - Enter " + prompt);
                String dateStr = sc.nextLine();
                return LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println(studentId + " - Error: Invalid date format. Please use YYYY-MM-DD format.");
            }
        }
    }

    private static boolean getValidBoolean(Scanner sc, String studentId, String prompt) {
        while (true) {
            try {
                System.out.println(studentId + " - " + prompt);
                String input = sc.nextLine().toLowerCase();
                if (input.equals("true") || input.equals("false")) {
                    return Boolean.parseBoolean(input);
                } else {
                    throw new IllegalArgumentException("Please enter 'true' or 'false'.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(studentId + " - Error: " + e.getMessage());
            }
        }
    }

    // Method to display all data with student ID concatenation
    private static void displayAllData(ProcurementReport report, String studentId) {
        System.out.println(studentId + " - ");
        System.out.println(studentId + " - === ALL INSERTED DATA ===");
        System.out.println(studentId + " - Entity ID: " + report.getId());
        System.out.println(studentId + " - Created Date: " + report.getCreatedDate());
        System.out.println(studentId + " - Updated Date: " + report.getUpdatedDate());
        System.out.println(studentId + " - Organization Name: " + report.getOrgName());
        System.out.println(studentId + " - Address: " + report.getAddress());
        System.out.println(studentId + " - Contact Email: " + report.getContactEmail());
        System.out.println(studentId + " - Department Name: " + report.getDeptName());
        System.out.println(studentId + " - Manager: " + report.getManager());
        System.out.println(studentId + " - Supplier Name: " + report.getSupplierName());
        System.out.println(studentId + " - Supplier TIN: " + report.getSupplierTIN());
        System.out.println(studentId + " - Supplier Contact: " + report.getContact());
        System.out.println(studentId + " - Product Name: " + report.getProductName());
        System.out.println(studentId + " - Quantity: " + report.getQuantity());
        System.out.println(studentId + " - Unit Price: " + report.getUnitPrice());
        System.out.println(studentId + " - Total Price: " + report.getTotalPrice());
        System.out.println(studentId + " - Purchase Order Number: " + report.getOrderNumber());
        System.out.println(studentId + " - Order Date: " + report.getOrderDate());
        System.out.println(studentId + " - Delivery Date: " + report.getDeliveryDate());
        System.out.println(studentId + " - Delivery Status: " + report.getDeliveryStatus());
        System.out.println(studentId + " - Inspector Name: " + report.getInspectorName());
        System.out.println(studentId + " - Inspection Passed: " + report.isPassed());
        System.out.println(studentId + " - Invoice Number: " + report.getInvoiceNumber());
        System.out.println(studentId + " - Invoice Date: " + report.getInvoiceDate());
        System.out.println(studentId + " - Total Purchase Amount: " + report.getTotalPurchase());
        System.out.println(studentId + " - ");
        System.out.println(studentId + " - === END OF REPORT ===");
    }
}