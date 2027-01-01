
import java.time.LocalDate;

public class HotfixTest {
    public static void main(String[] args) {

        RoomManagement roomManagement = new RoomManagement();
        BookingManagement bookingManagement = new BookingManagement();

        Room room = roomManagement.findRoomByNumber(101);

        System.out.println("===== HOTFIX VALIDATION TEST =====");

        boolean result = bookingManagement.createBooking(
            99,
            "C101",
            room,
            LocalDate.now().minusDays(5),
            LocalDate.now().minusDays(2)
        );

        System.out.println("Past date booking accepted: " + result);
    }
}
