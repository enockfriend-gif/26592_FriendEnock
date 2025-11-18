package enock26592.q2;



import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String STUDENT_ID = "26592";  // CHANGE IF NEEDED

        System.out.println(STUDENT_ID);

        try {
            System.out.println(STUDENT_ID + " - Enter Airport ID: ");
            int id = Integer.parseInt(sc.nextLine().trim());

            System.out.println(STUDENT_ID + " - Enter Airport Name: ");
            String airportName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Airport Code (e.g. KGL): ");
            String airportCode = sc.nextLine().toUpperCase();

            System.out.println(STUDENT_ID + " - Enter Airport Location: ");
            String location = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Airline Name: ");
            String airlineName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Airline Code (e.g. WB): ");
            String airlineCode = sc.nextLine().toUpperCase();

            System.out.println(STUDENT_ID + " - Enter Airline Contact Email: ");
            String contactEmail = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Flight Number: ");
            String flightNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Departure City: ");
            String departure = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Destination City: ");
            String destination = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Base Fare (RWF): ");
            double baseFare = Double.parseDouble(sc.nextLine().trim());

            System.out.println(STUDENT_ID + " - Enter Pilot Name: ");
            String pilotName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Pilot License Number: ");
            String licenseNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Pilot Experience Years: ");
            int experienceYears = Integer.parseInt(sc.nextLine().trim());

            System.out.println(STUDENT_ID + " - Enter Cabin Crew Name: ");
            String crewName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Cabin Crew Role: ");
            String role = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Cabin Crew Shift (Day/Night): ");
            String shift = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Passenger Name: ");
            String passengerName = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Passenger Age: ");
            int age = Integer.parseInt(sc.nextLine().trim());

            System.out.println(STUDENT_ID + " - Enter Passenger Gender (Male/Female): ");
            String gender = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Seat Number: ");
            String seatNumber = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Travel Class (Economy/Business/First): ");
            String travelClass = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Payment Method: ");
            String paymentMethod = sc.nextLine();

            System.out.println(STUDENT_ID + " - Enter Amount Paid: ");
            double amountPaid = Double.parseDouble(sc.nextLine().trim());

            System.out.println(STUDENT_ID + " - Enter Ticket Number: ");
            String ticketNumber = sc.nextLine();

            Ticket ticket = new Ticket(id, airportName, airportCode, location,
                    airlineName, airlineCode, contactEmail,
                    flightNumber, departure, destination, baseFare,
                    pilotName, licenseNumber, experienceYears,
                    crewName, role, shift,
                    passengerName, age, gender,
                    seatNumber, travelClass,
                    paymentMethod, amountPaid,
                    ticketNumber);

            System.out.println(STUDENT_ID);
            System.out.println(STUDENT_ID + " - === FLIGHT TICKET BOOKING SUCCESSFUL ===");
            System.out.println(STUDENT_ID);
            ticket.displayWithStudentId(STUDENT_ID);
            System.out.println(STUDENT_ID);
            System.out.println(STUDENT_ID + " - END OF OUTPUT");

        } catch (Exception e) {
            System.out.println(STUDENT_ID + " - ERROR: " + e.getMessage());
        } finally {
            sc.close();
            System.out.println(STUDENT_ID + " - Scanner closed.");
        }
    }
}
