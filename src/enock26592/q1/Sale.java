package enock26592.q1;

import java.util.Date;

public class Sale extends Purchase {
    private Date saleDate;
    private int soldQuantity;
    private String customerName;

    public Sale(int id, Date c, Date u, String wName, String loc, String contact,
                String catName, String catCode,
                String supName, String supEmail, String supPhone,
                String productName, double unitPrice, int stockLimit,
                int qtyAvail, int reorder,
                Date purchaseDate, int purchasedQty, String supplier,
                Date saleDate, int soldQuantity, String customerName) {
        super(id, c, u, wName, loc, contact, catName, catCode,
                supName, supEmail, supPhone, productName, unitPrice, stockLimit,
                qtyAvail, reorder, purchaseDate, purchasedQty, supplier);
        if (soldQuantity <= 0) throw new IllegalArgumentException("Sold qty > 0");
        this.saleDate = saleDate;
        this.soldQuantity = soldQuantity;
        this.customerName = customerName;
    }

    public Date getSaleDate() { return saleDate; }
    public int getSoldQuantity() { return soldQuantity; }
    public String getCustomerName() { return customerName; }
}