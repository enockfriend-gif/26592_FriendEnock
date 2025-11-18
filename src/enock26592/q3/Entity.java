package enock26592.q3;

import java.time.LocalDate;

public class Entity {
    private int id;
    private LocalDate createdDate;
    private LocalDate updatedDate;

    public Entity(int id) throws TaxDataException {
        if (id <= 0) throw new TaxDataException("ID must be greater than 0.");
        this.id = id;
        this.createdDate = LocalDate.now();
        this.updatedDate = LocalDate.now();
    }

    public int getId() { return id; }
    public LocalDate getCreatedDate() { return createdDate; }
    public LocalDate getUpdatedDate() { return updatedDate; }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }

    public void display() {
        System.out.println("Entity ID: " + id + ", Created: " + createdDate + ", Updated: " + updatedDate);
    }
}}