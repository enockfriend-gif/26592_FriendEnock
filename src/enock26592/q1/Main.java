package enock26592.q1;

import java.util.*;

public class Main {
    private static final String ID = "26592";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(ID);

        try {
            System.out.println(ID + " - ================= STOCK MANAGEMENT SYSTEM ================");
            System.out.println(ID);


            String warehouseName = getString("Warehouse Name");
            String location      = getString("Warehouse Location");
            String warehousePhone= getPhone("Warehouse Phone");

            String categoryName  = getString("Category Name");
            String categoryCode  = getCategoryCode();

            String supplierName  = getString("Supplier Name");
            String supplierEmail = getEmail();
            String supplierPhone = getPhone("Supplier Phone");

            String productName   = getString("Product Name");
            double unitPrice     = getPositiveDouble("Unit Price (RWF)");
            int stockLimit       = getNonNegativeInt("Stock Limit");

            int quantityAvailable = getNonNegativeInt("Current Quantity Available");
            int reorderLevel     = getNonNegativeInt("Reorder Level");

            int purchasedQty     = getPositiveInt("Purchased Quantity");
            String purchaseSupplier = getString("Purchase Supplier Name");

            int soldQty          = getNonNegativeInt("Sold Quantity");
            String customerName  = getString("Customer Name");

            String remarks       = getString("Report Remarks");

            Date now = new Date();

            StockReport report = new StockReport(
                    1, now, now,
                    warehouseName, location, warehousePhone,
                    categoryName, categoryCode,
                    supplierName, supplierEmail, supplierPhone,
                    productName, unitPrice, stockLimit,
                    quantityAvailable, reorderLevel,
                    now, purchasedQty, purchaseSupplier,
                    now, soldQty, customerName,
                    quantityAvailable, unitPrice * quantityAvailable,
                    now, remarks
            );


            System.out.println(ID);
            System.out.println(ID + " - ================= ALL ENTERED DATA ====================");
            System.out.println(ID);

            System.out.println(ID + " - Warehouse        : " + report.getWarehouseName());
            System.out.println(ID + " - Location         : " + report.getLocation());
            System.out.println(ID + " - Warehouse Phone  : " + report.getContactNumber());

            System.out.println(ID + " - Category         : " + report.getCategoryName());
            System.out.println(ID + " - Category Code    : " + report.getCategoryCode());

            System.out.println(ID + " - Supplier         : " + report.getSupplierName());
            System.out.println(ID + " - Supplier Email   : " + report.getSupplierEmail());
            System.out.println(ID + " - Supplier Phone   : " + report.getSupplierPhone());

            System.out.println(ID + " - Product          : " + report.getProductName());
            System.out.println(ID + " - Unit Price       : " + report.getUnitPrice() + " RWF");
            System.out.println(ID + " - Stock Limit      : " + report.getStockLimit());

            System.out.println(ID + " - Current Stock    : " + report.getQuantityAvailable() + " units");
            System.out.println(ID + " - Reorder Level    : " + report.getReorderLevel());

            System.out.println(ID + " - Purchased Qty    : " + report.getPurchasedQuantity() + " units");
            System.out.println(ID + " - From Supplier    : " + report.getSupplier());

            System.out.println(ID + " - Sold Qty         : " + report.getSoldQuantity() + " units");
            System.out.println(ID + " - To Customer      : " + report.getCustomerName());

            System.out.println(ID + " - Total Stock Value: " + String.format("%,.2f", report.getStockValue()) + " RWF");
            System.out.println(ID + " - Remarks          : " + remarks);

            System.out.println(ID);
            System.out.println(ID + " - ================= OFFICIAL REPORT =====================");
            System.out.println(ID);


            report.generateReportWithId(ID);

            System.out.println(ID);
            System.out.println(ID + " - PROGRAM COMPLETED SUCCESSFULLY - THANK YOU!");
            System.out.println(ID);

        } catch (Exception e) {
            System.out.println(ID + " - ERROR: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println(ID + " - Scanner closed. End of program.");
        }
    }


    private static String getString(String field) {
        while (true) {
            System.out.println(ID + " - Enter " + field + ":");
            String s = new Scanner(System.in).nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.println(ID + " - Cannot be empty!");
        }
    }

    private static String getPhone(String field) {
        while (true) {
            System.out.println(ID + " - Enter " + field + " (10 digits):");
            String p = new Scanner(System.in).nextLine().trim();
            if (p.matches("\\d{10}")) return p;
            System.out.println(ID + " - Must be exactly 10 digits!");
        }
    }

    private static String getEmail() {
        while (true) {
            System.out.println(ID + " - Enter Supplier Email:");
            String e = new Scanner(System.in).nextLine().trim();
            if (e.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) return e;
            System.out.println(ID + " - Invalid email format!");
        }
    }

    private static String getCategoryCode() {
        while (true) {
            System.out.println(ID + " - Enter Category Code (≥3 alphanumeric):");
            String c = new Scanner(System.in).nextLine().trim();
            if (c.length() >= 3 && c.matches("[A-Za-z0-9]+")) return c;
            System.out.println(ID + " - Must be at least 3 letters/numbers!");
        }
    }

    private static double getPositiveDouble(String field) {
        while (true) {
            System.out.println(ID + " - Enter " + field + ":");
            try {
                double d = Double.parseDouble(new Scanner(System.in).nextLine().trim());
                if (d > 0) return d;
                System.out.println(ID + " - Must be greater than 0!");
            } catch (Exception e) {
                System.out.println(ID + " - Invalid number!");
            }
        }
    }

    private static int getNonNegativeInt(String field) {
        while (true) {
            System.out.println(ID + " - Enter " + field + ":");
            try {
                int i = Integer.parseInt(new Scanner(System.in).nextLine().trim());
                if (i >= 0) return i;
                System.out.println(ID + " - Cannot be negative!");
            } catch (Exception e) {
                System.out.println(ID + " - Invalid integer!");
            }
        }
    }

    private static int getPositiveInt(String field) {
        while (true) {
            System.out.println(ID + " - Enter " + field + ":");
            try {
                int i = Integer.parseInt(new Scanner(System.in).nextLine().trim());
                if (i > 0) return i;
                System.out.println(ID + " - Must be greater than 0!");
            } catch (Exception e) {
                System.out.println(ID + " - Invalid integer!");
            }
        }
    }
}