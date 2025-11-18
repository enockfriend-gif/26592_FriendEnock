package enock26592.q5;

public class Institution extends Entity {
    private String institutionName;
    private String code;
    private String address;

    public Institution(int id, String institutionName, String code, String address) throws Exception {
        super(id);
        if (code == null || code.length() < 3) throw new Exception("Institution code must be ≥ 3 chars.");
        this.institutionName = institutionName;
        this.code = code;
        this.address = address;
    }

    public String getInstitutionName() { return institutionName; }
    public String getCode() { return code; }
    public String getAddress() { return address; }

    public void display() {
        super.display();
        System.out.println("Institution: " + institutionName + ", Code: " + code + ", Address: " + address);
    }
}




