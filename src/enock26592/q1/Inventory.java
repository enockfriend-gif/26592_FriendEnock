package enock26592.q1;

import java.util.Date;

public class Inventory extends Sale {
    private int totalItems;
    private double stockValue;

    public Inventory(int id, Date c, Date u, String wName, String location, String contact,
                     String categoryName, String categoryCode,
                     String supplierName, String supplierEmail, String supplierPhone,
                     String productName, double unitPrice, int stockLimit,
                     int quantityAvailable, int reorderLevel,
                     Date purchaseDate, int purchasedQuantity, String supplier,
                     Date saleDate, int soldQuantity, String customerName,
                     int totalItems, double stockValue) {
        super(id, c, u, wName, location, contact, categoryName, categoryCode,
                supplierName, supplierEmail, supplierPhone,
                productName, unitPrice, stockLimit,
                quantityAvailable, reorderLevel,
                purchaseDate, purchasedQuantity, supplier,
                saleDate, soldQuantity, customerName);
        this.totalItems = totalItems;
        this.stockValue = stockValue;
    }

    public int getTotalItems() { return totalItems; }
    public double getStockValue() { return stockValue; }
}