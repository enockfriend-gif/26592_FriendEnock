package enock26592.q4;

import java.time.LocalDate;

public class Inspection extends Delivery {
    private String inspectorName;
    private boolean passed;

    public Inspection(int id, String orgName, String address, String contactEmail,
                      String deptName, String manager,
                      String supplierName, String supplierTIN, String contact,
                      String productName, int quantity, double unitPrice,
                      String orderNumber, LocalDate orderDate,
                      LocalDate deliveryDate, String deliveryStatus,
                      String inspectorName, boolean passed) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager,
                supplierName, supplierTIN, contact, productName, quantity, unitPrice,
                orderNumber, orderDate, deliveryDate, deliveryStatus);
        this.inspectorName = inspectorName;
        this.passed = passed;
    }

    public String getInspectorName() { return inspectorName; }
    public boolean isPassed() { return passed; }

    public void display() {
        super.display();
        System.out.println("Inspection by: " + inspectorName + ", Passed: " + passed);
    }
}