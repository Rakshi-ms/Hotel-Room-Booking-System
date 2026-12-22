import java.util.ArrayList;

public class RoomManagement {

    // Store all hotel rooms
    private ArrayList<Room> rooms;

    // Constructor
    public RoomManagement() {

        rooms = new ArrayList<>();

        // Adding initial rooms
        rooms.add(new Room(101, "Single", 1000));
        rooms.add(new Room(102, "Double", 1500));
        rooms.add(new Room(103, "Deluxe", 2500));
        rooms.add(new Room(104, "Single", 1000));
        rooms.add(new Room(105, "Suite", 3500));
    }

    // Add a new room
    public void addRoom(Room room) {

        if (findRoomByNumber(room.getRoomNumber()) != null) {
            System.out.println("Room number already exists!");
            return;
        }

        rooms.add(room);
        System.out.println("Room added successfully!");
    }

    // Display all rooms
    public void displayAllRooms() {

        System.out.println("\n--- All Hotel Rooms ---");

        for (Room room : rooms) {
            room.displayRoom();
        }
    }

    // Display available rooms
    public void displayAvailableRooms() {

        System.out.println("\n--- Available Rooms ---");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isAvailable()) {
                room.displayRoom();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    // Search room by room number
    public Room findRoomByNumber(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    // Update room availability
    public void updateAvailability(int roomNumber, boolean available) {

        Room room = findRoomByNumber(roomNumber);

        if (room != null) {
            room.setAvailable(available);
            System.out.println("Room availability updated!");
        } else {
            System.out.println("Room not found!");
        }
    }
}