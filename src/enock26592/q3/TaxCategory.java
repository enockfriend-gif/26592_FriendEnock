package enock26592.q3;

public class TaxCategory extends TaxAuthority {
    private String categoryName;
    private double rate;
    private String code;

    public TaxCategory(int id, String authorityName, String region, String email,
                       String categoryName, double rate, String code) throws TaxDataException {
        super(id, authorityName, region, email);
        if (rate <= 0) throw new TaxDataException("Tax rate must be greater than 0.");
        if (code == null || code.length() < 3) throw new TaxDataException("Category code must be at least 3 characters.");
        this.categoryName = categoryName;
        this.rate = rate;
        this.code = code;
    }

    public String getCategoryName() { return categoryName; }
    public double getRate() { return rate; }
    public String getCode() { return code; }

    public void display() {
        super.display();
        System.out.println("Tax Category: " + categoryName + ", Rate: " + rate + ", Code: " + code);
    }
}