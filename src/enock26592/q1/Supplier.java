package enock26592.q1;

import java.util.Date;

public class Supplier extends Category {
    private String supplierName;
    private String supplierEmail;
    private String supplierPhone;

    public Supplier(int id, Date c, Date u, String wName, String location, String contact,
                    String categoryName, String categoryCode,
                    String supplierName, String supplierEmail, String supplierPhone) {
        super(id, c, u, wName, location, contact, categoryName, categoryCode);
        if (!supplierEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$"))
            throw new IllegalArgumentException("Invalid supplier email");
        if (!supplierPhone.matches("\\d{10}"))
            throw new IllegalArgumentException("Supplier phone must be 10 digits");
        this.supplierName = supplierName;
        this.supplierEmail = supplierEmail;
        this.supplierPhone = supplierPhone;
    }

    public String getSupplierName() { return supplierName; }
    public String getSupplierEmail() { return supplierEmail; }
    public String getSupplierPhone() { return supplierPhone; }
}