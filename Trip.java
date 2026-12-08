public class Trip {
 
    private String route;
    private String date;
    private String time;
    private Seat[] seats;

    public Trip(String route, String date, String time, Seat[] seats) {
        this.route = route;
        this.date = date;
        this.time = time;
        this.seats = seats;
    }

    public String getRoute() {
        return route;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public void displayTrip() {
        System.out.println("Trip: " + route);
        System.out.println("Date: " + date + " Time: " + time);
        System.out.println("Seats:");
        for (int i = 0; i < seats.length; i++) {
            seats[i].displayInfo();
        }
    }

    public Seat findSeat(String seatNumber) {
        if (seatNumber == null) {
            return null;
        }
        String wanted = seatNumber.trim();
        for (int i = 0; i < seats.length; i++) {
            if (seats[i].getSeatNumber().equalsIgnoreCase(wanted)) {
                return seats[i];
            }
        }
        return null;
    }

    public static Trip createSampleTrip() {
        Seat[] seats = new Seat[8];
        seats[0] = new RegularSeat("A1");
        seats[1] = new RegularSeat("A2");
        seats[2] = new RegularSeat("A3");
        seats[3] = new RegularSeat("A4");
        seats[4] = new RegularSeat("A5");
        seats[5] = new RegularSeat("A6");
        seats[6] = new VipSeat("V1");
        seats[7] = new VipSeat("V2");
        return new Trip("Cebu South Bus Terminal to Oslob",
                "Dec 20, 2026", "6:00 AM", seats);
    }
}
