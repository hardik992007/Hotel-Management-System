// Hotel.java - Stores hotel information
public class Hotel {
    String name;
    String address;

    public Hotel(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void displayInfo() {
        System.out.println("Hotel: " + name);
        System.out.println("Address: " + address);
    }
}
