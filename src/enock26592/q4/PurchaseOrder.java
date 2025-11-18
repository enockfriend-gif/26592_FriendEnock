package enock26592.q4;

import java.time.LocalDate;

public class PurchaseOrder extends Product {
    private String orderNumber;
    private LocalDate orderDate;

    public PurchaseOrder(int id, String orgName, String address, String contactEmail,
                         String deptName, String manager,
                         String supplierName, String supplierTIN, String contact,
                         String productName, int quantity, double unitPrice,
                         String orderNumber, LocalDate orderDate) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager, supplierName, supplierTIN, contact,
                productName, quantity, unitPrice);
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
    }

    public String getOrderNumber() { return orderNumber; }
    public LocalDate getOrderDate() { return orderDate; }

    public void display() {
        super.display();
        System.out.println("Purchase Order Number: " + orderNumber + ", Order Date: " + orderDate);
    }
}