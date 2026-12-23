import java.time.LocalDate;

public class HotelTesting {

    public static void main(String[] args) {

        System.out.println("===== HOTEL BOOKING SYSTEM TESTING =====");

        // 1. Test Room Management
        System.out.println("\n1. ROOM MANAGEMENT TEST");

        RoomManagement roomManagement = new RoomManagement();

        roomManagement.displayAllRooms();

        Room room = roomManagement.findRoomByNumber(101);

        if (room != null) {
            System.out.println("Room search test: PASSED");
        } else {
            System.out.println("Room search test: FAILED");
        }

        // 2. Test Customer Management
        System.out.println("\n2. CUSTOMER MANAGEMENT TEST");

        CustomerManagement customerManagement =
                new CustomerManagement();

        Customer customer = new Customer(
                "C101",
                "Rahul",
                "9876543210",
                "rahul@gmail.com",
                "Mandya"
        );

        customerManagement.addCustomer(customer);

        if (customerManagement.findCustomer("C101") != null) {
            System.out.println("Customer registration test: PASSED");
        } else {
            System.out.println("Customer registration test: FAILED");
        }

        // 3. Test Booking Management
        System.out.println("\n3. BOOKING MANAGEMENT TEST");

        BookingManagement bookingManagement =
                new BookingManagement();

        boolean bookingCreated = bookingManagement.createBooking(
                1,
                "C101",
                room,
                LocalDate.now(),
                LocalDate.now().plusDays(2)
        );

        if (bookingCreated) {
            System.out.println("Booking creation test: PASSED");
        } else {
            System.out.println("Booking creation test: FAILED");
        }

        // 4. Test Billing Management
        System.out.println("\n4. BILLING MANAGEMENT TEST");

        BillingManagement billingManagement =
                new BillingManagement();

        if (bookingCreated) {
            Booking booking = bookingManagement.searchBooking(1);

            if (booking != null) {
                boolean billCreated =
                        billingManagement.generateBill(1, booking);

                if (billCreated) {
                    System.out.println("Billing test: PASSED");
                } else {
                    System.out.println("Billing test: FAILED");
                }
            }
        }

        System.out.println("\n===== TESTING COMPLETED =====");
    }
}