package enock26592.q4;

import java.time.LocalDate;

public final class ProcurementReport extends Invoice {
    private double totalPurchase;

    public ProcurementReport(int id, String orgName, String address, String contactEmail,
                             String deptName, String manager,
                             String supplierName, String supplierTIN, String contact,
                             String productName, int quantity, double unitPrice,
                             String orderNumber, LocalDate orderDate,
                             LocalDate deliveryDate, String deliveryStatus,
                             String inspectorName, boolean passed,
                             String invoiceNumber, LocalDate invoiceDate) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager,
                supplierName, supplierTIN, contact, productName, quantity, unitPrice,
                orderNumber, orderDate, deliveryDate, deliveryStatus, inspectorName, passed,
                invoiceNumber, invoiceDate);
        this.totalPurchase = getTotalPrice();
    }

    public double getTotalPurchase() { return totalPurchase; }

    public void display() {
        super.display();
        System.out.println("Total Purchase Amount: " + totalPurchase);
    }
}