package enock26592.q2;



import java.time.LocalDate;

public final class Ticket extends Payment {
    private String ticketNumber;
    private LocalDate issueDate;

    public Ticket(int id, String airportName, String code, String location,
                  String airlineName, String airlineCode, String contactEmail,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age, String gender,
                  String seatNumber, String travelClass,
                  String paymentMethod, double amountPaid,
                  String ticketNumber) {
        super(id, airportName, code, location, airlineName, airlineCode, contactEmail,
                flightNumber, departure, destination, baseFare, pilotName, licenseNumber, experienceYears,
                crewName, role, shift, passengerName, age, gender, seatNumber, travelClass,
                paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
        this.issueDate = LocalDate.now();
    }

    public String getTicketNumber() { return ticketNumber; }
    public LocalDate getIssueDate() { return issueDate; }

    public double calculateFare() {
        double tax = 0.10 * getBaseFare();
        double discount = 0.05 * getBaseFare();
        return getBaseFare() + tax - discount;
    }

    // REQUIRED METHOD: Displays everything with Student ID prefix
    public void displayWithStudentId(String studentId) {
        System.out.println(studentId + " - Airport: " + getAirportName() + " (" + getCode() + "), Location: " + getLocation());
        System.out.println(studentId + " - Airline: " + getAirlineName() + " (" + getAirlineCode() + ")");
        System.out.println(studentId + " - Contact Email: " + getContactEmail());
        System.out.println(studentId + " - Flight: " + getFlightNumber() + " | " + getDeparture() + " to " + getDestination());
        System.out.println(studentId + " - Base Fare: " + getBaseFare() + " RWF");
        System.out.println(studentId + " - Pilot: " + getPilotName() + " | License: " + getLicenseNumber());
        System.out.println(studentId + " - Experience: " + getExperienceYears() + " years");
        System.out.println(studentId + " - Cabin Crew: " + getCrewName() + " | Role: " + getRole() + " | Shift: " + getShift());
        System.out.println(studentId + " - Passenger: " + getPassengerName() + " | Age: " + getAge() + " | Gender: " + getGender());
        System.out.println(studentId + " - Seat: " + getSeatNumber() + " | Class: " + getTravelClass());
        System.out.println(studentId + " - Booking Date: " + getBookingDate());
        System.out.println(studentId + " - Payment Method: " + getPaymentMethod() + " | Amount Paid: " + getAmountPaid());
        System.out.println(studentId + " - Ticket Number: " + getTicketNumber());
        System.out.println(studentId + " - Issue Date: " + getIssueDate());
        System.out.println(studentId + " - TOTAL FARE (10% tax, 5% discount): " + calculateFare() + " RWF");
    }
}