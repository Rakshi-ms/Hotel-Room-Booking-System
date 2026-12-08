
public class RoomManagement {

    static int roomNumber[] = {101, 102, 103};

    static String roomType[] = {
        "Single", "Double", "Deluxe"
    };

    static int roomPrice[] = {1000, 1500, 2500};

    static boolean available[] = {
        true, true, true
    };

    // Display all rooms
    public static void displayAllRooms() {

        System.out.println("\nALL HOTEL ROOMS");

        for (int i = 0; i < roomNumber.length; i++) {

            System.out.println("Room Number: " + roomNumber[i]);
            System.out.println("Room Type: " + roomType[i]);
            System.out.println("Room Price: Rs." + roomPrice[i]);

            System.out.println("Status: " +
                (available[i] ? "Available" : "Booked"));

            System.out.println("-------------------");
        }
    }

    // Display available rooms
    public static void displayAvailableRooms() {

        System.out.println("\nAVAILABLE ROOMS");

        for (int i = 0; i < roomNumber.length; i++) {

            if (available[i]) {

                System.out.println(
                    roomNumber[i] + " - " +
                    roomType[i] + " - Rs." +
                    roomPrice[i]
                );
            }
        }
    }

    public static void main(String[] args) {

        displayAllRooms();

        displayAvailableRooms();
    }
}
