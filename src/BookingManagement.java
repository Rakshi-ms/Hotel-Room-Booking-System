
import java.time.LocalDate;
import java.util.ArrayList;

public class BookingManagement {

    private ArrayList<Booking> bookings = new ArrayList<>();

    public boolean createBooking(int bookingId, String customerId,
                                 Room room, LocalDate checkIn,
                                 LocalDate checkOut) {

        if (room == null || !room.isAvailable()) {
            System.out.println("Room is not available.");
            return false;
        }

        if (checkIn == null || checkOut == null ||
            checkIn.isBefore(LocalDate.now()) ||
            !checkOut.isAfter(checkIn)) {
            System.out.println("Invalid booking dates.");
            return false;
        }

        if (customerId == null || customerId.trim().isEmpty()) {
            System.out.println("Invalid customer ID.");
            return false;
        }

        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                System.out.println("Booking ID already exists.");
                return false;
            }
        }

        Booking booking = new Booking(
            bookingId, customerId, room, checkIn, checkOut
        );

        bookings.add(booking);
        room.setAvailable(false);

        System.out.println("Booking created successfully!");
        return true;
    }

    public void displayAllBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBooking();
        }
    }

    public Booking searchBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getBookingId() == bookingId) {
                return booking;
            }
        }

        System.out.println("Booking not found.");
        return null;
    }
}
