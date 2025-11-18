package enock26592.q4;

public class Supplier extends Department {
    private String supplierName;
    private String supplierTIN;
    private String contact;

    public Supplier(int id, String orgName, String address, String contactEmail,
                    String deptName, String manager,
                    String supplierName, String supplierTIN, String contact) throws Exception {
        super(id, orgName, address, contactEmail, deptName, manager);
        if (supplierTIN == null || supplierTIN.length() < 3)
            throw new Exception("Supplier TIN must be at least 3 characters.");
        this.supplierName = supplierName;
        this.supplierTIN = supplierTIN;
        this.contact = contact;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierTIN() { return supplierTIN; }
    public String getContact() { return contact; }

    public void display() {
        super.display();
        System.out.println("Supplier: " + supplierName + ", TIN: " + supplierTIN + ", Contact: " + contact);
    }
}