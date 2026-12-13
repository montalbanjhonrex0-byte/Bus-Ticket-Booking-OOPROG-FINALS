public abstract class Seat implements Bookable {

    private String seatNumber;
    private boolean booked;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isBooked() {
        return booked;
    }

    public abstract double getPrice();

    public abstract String getSeatType();

    public boolean book() {
        if (booked) {
            return false;
        }
        booked = true;
        return true;
    }
 
    public boolean cancel() {
        if (!booked) {
            return false;
        }
        booked = false;
        return true;
    }

    public void displayInfo() {
        String status;
        if (booked) {
            status = "Booked";
        } else {
            status = "Open";
        } 
        System.out.println(String.format("%-4s %-8s PHP %8.2f %s",
                seatNumber, getSeatType(), getPrice(), status));
    }
}
