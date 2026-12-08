public class RegularSeat extends Seat {

    public RegularSeat(String seatNumber) {
        super(seatNumber);
    }

    public double getPrice() {
        return 250.0;
    }

    public String getSeatType() {
        return "Regular";
    }
} 
