package hbs;

public class Reservation {

    private int reservationId;
    private Customer customer;
    private Room room;
    private static int count = 101;
    private int stayDuration;
    private String status;

    public Reservation(Customer customer, Room room, int stayDuration) {
        this.reservationId = count++;
        this.customer = customer;
        this.room = room;

        this.stayDuration = stayDuration;

        this.status = "Confirmed";
    }

    // Getters and Setters
    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public int getStayDuration() {
        return stayDuration;
    }

    public void setStayDuration(int stayDuration) {
        this.stayDuration = stayDuration;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public static int getCount() {
        return count;
    }

    public static void setCount(int count) {
        Reservation.count = count;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double calcTotalPrice() {

        double total = getStayDuration() * getRoom().getPricePerNight();

        return total;

    }

    public void display() {
        System.out.println("Reservation Details:");
        System.out.println("ID: " + reservationId);
        System.out.println("Customer: " + customer.getName());

        System.out.println("Stay Duration: " + stayDuration);
        System.out.println("Room information");
        System.out.println(room);

    }
}
