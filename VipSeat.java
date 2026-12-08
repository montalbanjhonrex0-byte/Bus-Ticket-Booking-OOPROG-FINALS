public class VipSeat extends Seat {

    public VipSeat(String seatNumber) {
        super(seatNumber);
    }

    public double getPrice() {
        return 400.0;
    }

    public String getSeatType() {
        return "VIP";
    }
}
 
