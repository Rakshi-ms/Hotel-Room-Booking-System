
import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);
    private static final HotelData data = new HotelData();

    public static void main(String[] args) {

        int choice;

        System.out.println("==================================");
        System.out.println("   HOTEL ROOM BOOKING SYSTEM");
        System.out.println("==================================");

        do {
            System.out.println("\n----------- MAIN MENU -----------");
            System.out.println("1. Register Customer");
            System.out.println("2. Display Customers");
            System.out.println("3. Display All Rooms");
            System.out.println("4. Display Available Rooms");
            System.out.println("5. Book a Room");
            System.out.println("6. Display All Bookings");
            System.out.println("7. Generate Bill");
            System.out.println("8. Make Payment");
            System.out.println("9. Display All Bills");
            System.out.println("10. Cancel Booking");
            System.out.println("11. Display Cancellations");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    registerCustomer();
                    break;

                case 2:
                    data.getCustomerManagement().displayAllCustomers();
                    break;

                case 3:
                    data.getRoomManagement().displayAllRooms();
                    break;

                case 4:
                    data.getRoomManagement().displayAvailableRooms();
                    break;

                case 5:
                    bookRoom();
                    break;

                case 6:
                    data.getBookingManagement().displayAllBookings();
                    break;

                case 7:
                    generateBill();
                    break;

                case 8:
                    makePayment();
                    break;

                case 9:
                    data.getBillingManagement().displayAllBills();
                    break;

                case 10:
                    cancelBooking();
                    break;

                case 11:
                    data.getCancellationManagement()
                        .displayAllCancellations();
                    break;

                case 0:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 0);

        sc.close();
    }

    // Read integer safely
    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    // Register customer
    private static void registerCustomer() {

        System.out.println("\n--- CUSTOMER REGISTRATION ---");

        System.out.print("Enter Customer ID: ");
        String id = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        Customer customer =
            new Customer(id, name, phone, email, address);

        data.getCustomerManagement().addCustomer(customer);
    }

    // Book a room
    private static void bookRoom() {

        System.out.println("\n--- ROOM BOOKING ---");

        System.out.print("Enter Customer ID: ");
        String customerId = sc.nextLine();

        Customer customer =
            data.getCustomerManagement().findCustomer(customerId);

        if (customer == null) {
            System.out.println("Customer not found. Register first.");
            return;
        }

        data.getRoomManagement().displayAvailableRooms();

        System.out.print("Enter Room Number: ");
        int roomNumber = readInt();

        Room room =
            data.getRoomManagement().findRoomByNumber(roomNumber);

        if (room == null || !room.isAvailable()) {
            System.out.println("Room not available.");
            return;
        }

        System.out.print("Enter Booking ID: ");
        int bookingId = readInt();

        try {
            System.out.print("Enter Check-in Date (YYYY-MM-DD): ");
            LocalDate checkIn = LocalDate.parse(sc.nextLine());

            System.out.print("Enter Check-out Date (YYYY-MM-DD): ");
            LocalDate checkOut = LocalDate.parse(sc.nextLine());

            data.getBookingManagement().createBooking(
                bookingId, customerId, room, checkIn, checkOut
            );

        } catch (Exception e) {
            System.out.println("Invalid date. Use YYYY-MM-DD format.");
        }
    }

    // Generate bill
    private static void generateBill() {

        System.out.println("\n--- BILL GENERATION ---");

        System.out.print("Enter Booking ID: ");
        int bookingId = readInt();

        Booking booking =
            data.getBookingManagement().searchBooking(bookingId);

        if (booking == null) {
            System.out.println("Cannot generate bill.");
            return;
        }

        System.out.print("Enter Bill ID: ");
        int billId = readInt();

        data.getBillingManagement().generateBill(billId, booking);
    }

    // Make payment
    private static void makePayment() {

        System.out.println("\n--- PAYMENT ---");

        System.out.print("Enter Bill ID: ");
        int billId = readInt();

        data.getBillingManagement().makePayment(billId);
    }

    // Cancel booking
    private static void cancelBooking() {

        System.out.println("\n--- BOOKING CANCELLATION ---");

        System.out.print("Enter Booking ID: ");
        int bookingId = readInt();

        Booking booking =
            data.getBookingManagement().searchBooking(bookingId);

        if (booking == null) {
            System.out.println("Booking not found.");
            return;
        }

        Room room =
            data.getRoomManagement().findRoomByNumber(
                booking.getRoomNumber()
            );

        System.out.print("Enter Cancellation ID: ");
        int cancellationId = readInt();

        System.out.print("Enter Cancellation Reason: ");
        String reason = sc.nextLine();

        data.getCancellationManagement().cancelBooking(
            cancellationId, booking, room, reason
        );
    }
}
