package enock26592.q6;

public class Organization extends Entity {
    private String orgName;
    private String orgCode;
    private String rssbNumber;
    private String contactEmail;

    public Organization(int id, String orgName, String orgCode, String rssbNumber, String contactEmail) throws Exception {
        super(id);
        if (orgCode == null || orgCode.length() < 3) throw new Exception("Org code must be ≥ 3 chars.");
        if (rssbNumber == null || !rssbNumber.matches("\\d{8}")) throw new Exception("RSSB number must be 8 digits.");
        if (contactEmail == null || !contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new Exception("Invalid email.");
        this.orgName = orgName;
        this.orgCode = orgCode;
        this.rssbNumber = rssbNumber;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getOrgCode() { return orgCode; }
    public String getRssbNumber() { return rssbNumber; }
    public String getContactEmail() { return contactEmail; }

    public void display() {
        super.display();
        System.out.println("Organization: " + orgName + ", Code: " + orgCode + ", RSSB: " + rssbNumber + ", Email: " + contactEmail);
    }
}
