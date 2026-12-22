import java.util.ArrayList;

public class CancellationManagement {
    private ArrayList<Cancellation> cancellations = new ArrayList<>();

    public boolean cancelBooking(int cancellationId,
                                 Booking booking,
                                 Room room,
                                 String reason) {
        if (booking == null || room == null) {
            System.out.println("Invalid booking or room.");
            return false;
        }

        if (reason == null || reason.trim().isEmpty()) {
            System.out.println("Please provide a cancellation reason.");
            return false;
        }

        for (Cancellation cancellation : cancellations) {
            if (cancellation.getCancellationId() == cancellationId) {
                System.out.println("Cancellation ID already exists.");
                return false;
            }

            if (cancellation.getBooking().getBookingId()
                    == booking.getBookingId()) {
                System.out.println("This booking is already cancelled.");
                return false;
            }
        }

        Cancellation cancellation =
                new Cancellation(cancellationId, booking, reason);

        cancellations.add(cancellation);

        // Make the room available again
        room.setAvailable(true);

        System.out.println("Booking cancelled successfully!");
        cancellation.displayCancellation();

        return true;
    }

    public void displayAllCancellations() {
        if (cancellations.isEmpty()) {
            System.out.println("No cancellation records found.");
            return;
        }

        for (Cancellation cancellation : cancellations) {
            cancellation.displayCancellation();
        }
    }

    public Cancellation searchCancellation(int cancellationId) {
        for (Cancellation cancellation : cancellations) {
            if (cancellation.getCancellationId() == cancellationId) {
                return cancellation;
            }
        }

        System.out.println("Cancellation record not found.");
        return null;
    }
}