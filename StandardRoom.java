package hbs;

public class Payment {

    private int paymentId;
    private int reservationId;
    private double amount;
    private boolean isProcessed;
    private static int count;

    public Payment(int reservationId, double amount) {
        this.paymentId = ++count;
        this.reservationId = reservationId;
        this.amount = amount;

        this.isProcessed = false; // Initially, the payment is not processed
    }

    // Getters and Setters
    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public int getReservationId() {
        return reservationId;
    }

    public void setReservationId(int reservationId) {
        this.reservationId = reservationId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isProcessed() {
        return isProcessed;
    }

    public void processPayment() {
        this.isProcessed = true; 
    }

    public void setIsProcessed(boolean isProcessed) {
        this.isProcessed = isProcessed;
    }

    public static void setCount(int count) {
        Payment.count = count;
    }

    @Override
    public String toString() {
        return "Payment ID: " + paymentId + ", Reservation ID: " + reservationId + ", Amount: " + amount + ", Processed: " + isProcessed;
    }

    public void display() {
        System.out.println("Payment Details:");
        System.out.println("ID: " + paymentId);
        System.out.println("Reservation ID: " + reservationId);
        System.out.println("Amount: " + amount);

        System.out.println("Processed: " + isProcessed);
    }
}
