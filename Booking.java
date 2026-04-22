// Booking.java - Represents a guest booking
public class Booking {
    int bookingId;
    String guestName;
    String phone;
    int roomNumber;
    String roomType;
    int daysStayed;
    int totalBill;

    public Booking(int bookingId, String guestName, String phone,
                   int roomNumber, String roomType, int daysStayed, int pricePerNight) {
        this.bookingId = bookingId;
        this.guestName = guestName;
        this.phone = phone;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.daysStayed = daysStayed;
        this.totalBill = pricePerNight * daysStayed;
    }

    public void displayBooking() {
        System.out.println("---------------------------");
        System.out.println("Booking ID : " + bookingId);
        System.out.println("Guest Name : " + guestName);
        System.out.println("Phone      : " + phone);
        System.out.println("Room No    : " + roomNumber);
        System.out.println("Room Type  : " + roomType);
        System.out.println("Days Stayed: " + daysStayed);
        System.out.println("Total Bill : Rs." + totalBill);
        System.out.println("---------------------------");
    }
}
