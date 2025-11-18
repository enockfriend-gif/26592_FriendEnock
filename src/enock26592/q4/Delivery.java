package enock26592.q4;

import java.time.LocalDate;

public class Delivery extends PurchaseOrder {
    private LocalDate deliveryDate;
    private String deliveryStatus;

    public Delivery(int id, String orgName, String address, String contactEmail,
                    String deptName, String manager,
                    String supplierName, String supplierTIN, String contact,
                    String productName, int quantity, double unitPrice,
                    String orderNumber, LocalDate orderDate,
                    LocalDate deliveryDate, String deliveryStatus) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager,
                supplierName, supplierTIN, contact, productName, quantity, unitPrice,
                orderNumber, orderDate);
        this.deliveryDate = deliveryDate;
        this.deliveryStatus = deliveryStatus;
    }

    public LocalDate getDeliveryDate() { return deliveryDate; }
    public String getDeliveryStatus() { return deliveryStatus; }

    public void display() {
        super.display();
        System.out.println("Delivery Date: " + deliveryDate + ", Status: " + deliveryStatus);
    }
}