// HotelManagement.java - Main file, run this
import java.util.Scanner;
import java.util.ArrayList;

public class HotelManagement {

    // List to store all bookings
    static ArrayList<Booking> bookings = new ArrayList<Booking>();

    // List of rooms in the hotel
    static Room[] rooms = {
        new Room(101, "Single", 1000),
        new Room(102, "Single", 1000),
        new Room(201, "Double", 2000),
        new Room(202, "Double", 2000),
        new Room(301, "Suite",  5000),
        new Room(302, "Suite",  5000)
    };

    static int bookingCounter = 1;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Hotel hotel = new Hotel("The Bennett Suites",
            "Plot Nos 8-11, TechZone 2, Greater Noida, UP 201310");
        hotel.displayInfo();

        int choice;
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. View All Rooms");
            System.out.println("2. Book a Room");
            System.out.println("3. View All Bookings");
            System.out.println("4. Generate Bill");
            System.out.println("5. Checkout (Cancel Booking)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: viewRooms();    break;
                case 2: bookRoom();     break;
                case 3: viewBookings(); break;
                case 4: generateBill(); break;
                case 5: checkout();     break;
                case 0: System.out.println("Thank you! Goodbye."); break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);
    }

    // 1. Display all rooms and their status
    static void viewRooms() {
        System.out.println("\n--- All Rooms ---");
        for (Room r : rooms) {
            r.displayRoom();
        }
    }

    // 2. Book a room
    static void bookRoom() {
        sc.nextLine(); // clear buffer
        System.out.print("Enter Guest Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        // Validate phone
        if (phone.length() != 10) {
            System.out.println("Invalid phone number. Must be 10 digits.");
            return;
        }

        System.out.println("Room Types: 1-Single(Rs.1000) 2-Double(Rs.2000) 3-Suite(Rs.5000)");
        System.out.print("Choose Room Type (1/2/3): ");
        int typeChoice = sc.nextInt();

        String roomType = "";
        if (typeChoice == 1)      roomType = "Single";
        else if (typeChoice == 2) roomType = "Double";
        else if (typeChoice == 3) roomType = "Suite";
        else { System.out.println("Invalid choice."); return; }

        System.out.print("Enter Days Stayed: ");
        int days = sc.nextInt();
        if (days <= 0) { System.out.println("Days must be greater than 0."); return; }

        // Find an available room of that type
        Room selectedRoom = null;
        for (Room r : rooms) {
            if (r.roomType.equals(roomType) && !r.isBooked) {
                selectedRoom = r;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Sorry, no " + roomType + " rooms available.");
            return;
        }

        // Create booking
        selectedRoom.isBooked = true;
        Booking b = new Booking(bookingCounter++, name, phone,
            selectedRoom.roomNumber, roomType, days, selectedRoom.pricePerNight);
        bookings.add(b);

        System.out.println("Booking successful! Your Booking ID is: " + b.bookingId);
        System.out.println("Room Number assigned: " + selectedRoom.roomNumber);
    }

    // 3. View all bookings
    static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        System.out.println("\n--- All Bookings ---");
        for (Booking b : bookings) {
            b.displayBooking();
        }
    }

    // 4. Generate bill for a booking
    static void generateBill() {
        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                System.out.println("\n===== BILL =====");
                b.displayBooking();
                System.out.println("Status: Bill Generated");
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }

    // 5. Checkout - free up the room
    static void checkout() {
        System.out.print("Enter Booking ID to checkout: ");
        int id = sc.nextInt();

        for (Booking b : bookings) {
            if (b.bookingId == id) {
                // Free the room
                for (Room r : rooms) {
                    if (r.roomNumber == b.roomNumber) {
                        r.isBooked = false;
                        break;
                    }
                }
                bookings.remove(b);
                System.out.println("Checkout successful. Room " + b.roomNumber + " is now available.");
                return;
            }
        }
        System.out.println("Booking ID not found.");
    }
}
