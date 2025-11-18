package enock26592.q4;

public class Product extends Supplier {
    private String productName;
    private int quantity;
    private double unitPrice;

    public Product(int id, String orgName, String address, String contactEmail,
                   String deptName, String manager,
                   String supplierName, String supplierTIN, String contact,
                   String productName, int quantity, double unitPrice) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager, supplierName, supplierTIN, contact);
        if (quantity <= 0 || unitPrice <= 0) throw new Exception("Quantity and Unit Price must be > 0.");
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public double getTotalPrice() {
        return quantity * unitPrice;
    }

    public void display() {
        super.display();
        System.out.println("Product: " + productName + ", Quantity: " + quantity + ", Unit Price: " + unitPrice);
    }
}