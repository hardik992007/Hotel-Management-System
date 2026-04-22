// Room.java - Represents a hotel room
public class Room {
    int roomNumber;
    String roomType;   // Single, Double, Suite
    int pricePerNight;
    boolean isBooked;

    public Room(int roomNumber, String roomType, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public void displayRoom() {
        System.out.println("Room No: " + roomNumber +
            " | Type: " + roomType +
            " | Price: Rs." + pricePerNight + "/night" +
            " | Status: " + (isBooked ? "Booked" : "Available"));
    }
}
