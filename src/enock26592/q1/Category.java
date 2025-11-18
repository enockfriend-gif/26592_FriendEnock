package enock26592.q1;

import java.util.Date;

public class Category extends Warehouse {
    private String categoryName;
    private String categoryCode;

    public Category(int id, Date c, Date u, String wName, String location, String contact,
                    String categoryName, String categoryCode) {
        super(id, c, u, wName, location, contact);
        if (categoryCode.length() < 3 || !categoryCode.matches("[A-Za-z0-9]+"))
            throw new IllegalArgumentException("Category code must be ≥3 alphanumeric chars");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }
}