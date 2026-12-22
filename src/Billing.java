public class Billing {
    private int billId;
    private Booking booking;
    private double totalAmount;
    private boolean paid;

    public Billing(int billId, Booking booking) {
        this.billId = billId;
        this.booking = booking;
        this.totalAmount = booking.getTotalAmount();
        this.paid = false;
    }

    public int getBillId() {
        return billId;
    }

    public Booking getBooking() {
        return booking;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void markAsPaid() {
        paid = true;
        System.out.println("Payment successful!");
    }

    public void displayBill() {
        System.out.println("------ HOTEL BILL ------");
        System.out.println("Bill ID: " + billId);
        System.out.println("Booking ID: " + booking.getBookingId());
        System.out.println("Customer ID: " + booking.getCustomerId());
        System.out.println("Room Number: " + booking.getRoomNumber());
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Payment Status: " +
                (paid ? "Paid" : "Pending"));
        System.out.println("------------------------");
    }
}