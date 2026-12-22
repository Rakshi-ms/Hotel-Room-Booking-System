public class Room {

    // Room details
    private int roomNumber;
    private String roomType;
    private double pricePerDay;
    private boolean available;

    // Constructor
    public Room(int roomNumber, String roomType, double pricePerDay) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerDay = pricePerDay;
        this.available = true;
    }

    // Getter methods
    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    // Update availability
    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Display room details
    public void displayRoom() {
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.println("Price Per Day: Rs. " + pricePerDay);

        if (available) {
            System.out.println("Availability: Available");
        } else {
            System.out.println("Availability: Booked");
        }

        System.out.println("--------------------------");
    }
}