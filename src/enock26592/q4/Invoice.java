package enock26592.q4;

import java.time.LocalDate;

public class Invoice extends Inspection {
    private String invoiceNumber;
    private LocalDate invoiceDate;

    public Invoice(int id, String orgName, String address, String contactEmail,
                   String deptName, String manager,
                   String supplierName, String supplierTIN, String contact,
                   String productName, int quantity, double unitPrice,
                   String orderNumber, LocalDate orderDate,
                   LocalDate deliveryDate, String deliveryStatus,
                   String inspectorName, boolean passed,
                   String invoiceNumber, LocalDate invoiceDate) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager,
                supplierName, supplierTIN, contact, productName, quantity, unitPrice,
                orderNumber, orderDate, deliveryDate, deliveryStatus, inspectorName, passed);
        this.invoiceNumber = invoiceNumber;
        this.invoiceDate = invoiceDate;
    }

    public String getInvoiceNumber() { return invoiceNumber; }
    public LocalDate getInvoiceDate() { return invoiceDate; }

    public void display() {
        super.display();
        System.out.println("Invoice Number: " + invoiceNumber + ", Invoice Date: " + invoiceDate);
    }
}