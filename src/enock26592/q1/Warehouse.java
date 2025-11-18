package enock26592.q1;

import java.util.Date;

public class Warehouse extends Entity {
    private String warehouseName;
    private String location;
    private String contactNumber;

    public Warehouse(int id, Date c, Date u, String warehouseName, String location, String contactNumber) {
        super(id, c, u);
        if (!contactNumber.matches("\\d{10}"))
            throw new IllegalArgumentException("Warehouse phone must be 10 digits");
        this.warehouseName = warehouseName;
        this.location = location;
        this.contactNumber = contactNumber;
    }

    public String getWarehouseName() { return warehouseName; }
    public String getLocation() { return location; }
    public String getContactNumber() { return contactNumber; }
}