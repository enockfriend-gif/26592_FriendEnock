package enock26592.q3;
public class TaxAuthority extends Entity {
    private String authorityName;
    private String region;
    private String email;

    public TaxAuthority(int id, String authorityName, String region, String email) throws TaxDataException {
        super(id);
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) {
            throw new TaxDataException("Invalid email address.");
        }
        this.authorityName = authorityName;
        this.region = region;
        this.email = email;
    }

    public String getAuthorityName() { return authorityName; }
    public String getRegion() { return region; }
    public String getEmail() { return email; }

    public void display() {
        System.out.println("Tax Authority: " + authorityName + ", Region: " + region + ", Email: " + email);
    }
}