import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private int bookingId;
    private String customerId;
    private int roomNumber;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private double totalAmount;

    public Booking(int bookingId, String customerId, Room room,
                   LocalDate checkInDate, LocalDate checkOutDate) {

        this.bookingId = bookingId;
        this.customerId = customerId;
        this.roomNumber = room.getRoomNumber();
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;

        long days = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        this.totalAmount = days * room.getPricePerDay();
    }

    public int getBookingId() {
        return bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void displayBooking() {
        System.out.println("Booking ID: " + bookingId);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("---------------------------");
    }
}