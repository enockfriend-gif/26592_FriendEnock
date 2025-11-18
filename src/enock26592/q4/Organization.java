package enock26592.q4;

public class Organization extends Entity {
    private String orgName;
    private String address;
    private String contactEmail;

    public Organization(int id, String orgName, String address, String contactEmail) throws Exception {
        super(id);
        if (contactEmail == null || !contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$"))
            throw new Exception("Invalid email address.");
        this.orgName = orgName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public String getOrgName() { return orgName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }

    public void display() {
        super.display();
        System.out.println("Organization: " + orgName + ", Address: " + address + ", Email: " + contactEmail);
    }
}