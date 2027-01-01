
public class HotelData {

    // Shared management objects
    private final RoomManagement roomManagement;
    private final BookingManagement bookingManagement;
    private final BillingManagement billingManagement;
    private final CancellationManagement cancellationManagement;
    private final CustomerManagement customerManagement;

    // Constructor
    public HotelData() {
        roomManagement = new RoomManagement();
        bookingManagement = new BookingManagement();
        billingManagement = new BillingManagement();
        cancellationManagement = new CancellationManagement();
        customerManagement = new CustomerManagement();
    }

    // Getter methods
    public RoomManagement getRoomManagement() {
        return roomManagement;
    }

    public BookingManagement getBookingManagement() {
        return bookingManagement;
    }

    public BillingManagement getBillingManagement() {
        return billingManagement;
    }

    public CancellationManagement getCancellationManagement() {
        return cancellationManagement;
    }

    public CustomerManagement getCustomerManagement() {
        return customerManagement;
    }
}

