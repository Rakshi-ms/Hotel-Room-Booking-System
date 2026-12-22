import java.time.LocalDate;

public class Cancellation {
    private int cancellationId;
    private Booking booking;
    private LocalDate cancellationDate;
    private String reason;

    public Cancellation(int cancellationId, Booking booking,
                        String reason) {
        this.cancellationId = cancellationId;
        this.booking = booking;
        this.cancellationDate = LocalDate.now();
        this.reason = reason;
    }

    public int getCancellationId() {
        return cancellationId;
    }

    public Booking getBooking() {
        return booking;
    }

    public LocalDate getCancellationDate() {
        return cancellationDate;
    }

    public String getReason() {
        return reason;
    }

    public void displayCancellation() {
        System.out.println("------ CANCELLATION DETAILS ------");
        System.out.println("Cancellation ID: " + cancellationId);
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Customer ID: " + booking.getCustomerId());
        System.out.println("Room Number: " + booking.getRoomNumber());
        System.out.println("Cancellation Date: " + cancellationDate);
        System.out.println("Reason: " + reason);
        System.out.println("---------------------------------");
    }
}