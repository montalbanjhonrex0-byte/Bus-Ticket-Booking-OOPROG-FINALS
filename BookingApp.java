import java.util.Scanner;

public class BookingApp {
    private static final int MAX_BOOKING_SEATS = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Load the sample trip once when the program starts
        Trip trip = Trip.createSampleTrip();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readMenuChoice(scanner);

            if (choice == 1) {
                trip.displayTrip();
            } else if (choice == 2) {
                handleBooking(scanner, trip);
            } else if (choice == 0) {
                running = false;
            } else {
                System.out.println("Invalid choice. Please enter 0, 1, or 2.");
            }
        }

        scanner.close();
    }

    // Prints the main menu options
    private static void printMenu() {
        System.out.println("===== BUS TICKET BOOKING =====");
        System.out.println("[1] View seats");
        System.out.println("[2] Book seats");
        System.out.println("[0] Exit");
        System.out.print("Choose: ");
    }

    // Reads a line safely and returns 0, 1, 2, or -1 for invalid input
    private static int readMenuChoice(Scanner scanner) {
        String line = scanner.nextLine().trim();
        try {
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Handles selecting seats, booking through Bookable, and printing the ticket
    private static void handleBooking(Scanner scanner, Trip trip) {
        Seat[] selectedSeats = new Seat[MAX_BOOKING_SEATS];
        int count = 0;

        while (count < MAX_BOOKING_SEATS) {
            System.out.print("Enter seat number: ");
            String seatInput = scanner.nextLine().trim();

            Seat seat = trip.findSeat(seatInput);
            if (seat == null) {
                System.out.println("Seat does not exist.");
                continue;
            }

            // Use the Bookable interface reference to book the seat
            Bookable bookableSeat = seat;
            boolean bookedNow = bookableSeat.book();
            if (!bookedNow) {
                System.out.println("Seat is already booked.");
                continue;
            }

            selectedSeats[count] = seat;
            count++;
            System.out.println(seat.getSeatNumber() + " added.");

            if (count == MAX_BOOKING_SEATS) {
                System.out.println("Maximum of 10 seats reached for this booking.");
                break;
            }

            String addMore = askAddAnother(scanner);
            if (addMore.equalsIgnoreCase("N")) {
                break;
            }
        }

        // Never print an empty ticket if no seats were booked
        if (count > 0) {
            printTicketSummary(trip, selectedSeats, count);
        }
    }

    // Prompts Y or N and repeats until a valid answer is entered
    private static String askAddAnother(Scanner scanner) {
        while (true) {
            System.out.print("Add another seat? (Y/N): ");
            String answer = scanner.nextLine().trim();
            if (answer.equalsIgnoreCase("Y") || answer.equalsIgnoreCase("N")) {
                return answer;
            }
            System.out.println("Please enter Y or N.");
        }
    }

    // Prints the formatted ticket summary and total fare from Seat objects
    private static void printTicketSummary(Trip trip, Seat[] selectedSeats, int count) {
        double total = 0.0;

        System.out.println();
        System.out.println("===== TICKET SUMMARY =====");
        System.out.println("Trip: " + trip.getRoute());
        System.out.println("Date: " + trip.getDate() + "   Time: " + trip.getTime());

        for (int i = 0; i < count; i++) {
            Seat s = selectedSeats[i];
            double fare = s.getPrice();
            total += fare;
            System.out.println(String.format("%-4s %-8s PHP %.2f",
                    s.getSeatNumber(), s.getSeatType(), fare));
        }

        System.out.println(String.format("TOTAL: PHP %.2f", total));
        System.out.println("==========================");
    }
}
