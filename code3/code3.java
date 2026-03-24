import java.io.*;
import java.util.*;

class Room {
    int roomNumber;
    String category;
    boolean isBooked;

    Room(int roomNumber, String category, boolean isBooked) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.isBooked = isBooked;
    }
}

public class code3 {

    static ArrayList<Room> rooms = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static String fileName = "rooms.txt";

    public static void main(String[] args) {

        loadRooms();

        while (true) {

            System.out.println("\n--- HOTEL RESERVATION SYSTEM ---");
            System.out.println("1. Search Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    searchRooms();
                    break;

                case 2:
                    bookRoom();
                    break;

                case 3:
                    cancelRoom();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    saveRooms();
                    System.out.println("Data saved. Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    static void loadRooms() {

        try {
            File file = new File(fileName);

            if (!file.exists()) {
                rooms.add(new Room(101, "Standard", false));
                rooms.add(new Room(102, "Standard", false));
                rooms.add(new Room(201, "Deluxe", false));
                rooms.add(new Room(202, "Deluxe", false));
                rooms.add(new Room(301, "Suite", false));
                saveRooms();
                return;
            }

            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");

                rooms.add(new Room(
                        Integer.parseInt(data[0]),
                        data[1],
                        Boolean.parseBoolean(data[2])));
            }

            fileScanner.close();

        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }

    static void saveRooms() {

        try {
            PrintWriter writer = new PrintWriter(new FileWriter(fileName));

            for (Room r : rooms) {
                writer.println(r.roomNumber + "," + r.category + "," + r.isBooked);
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    static void searchRooms() {

        System.out.println("\nAvailable Rooms:");

        for (Room r : rooms) {
            if (!r.isBooked) {
                System.out.println("Room " + r.roomNumber + " - " + r.category);
            }
        }
    }

    static void bookRoom() {

        System.out.print("Enter room number: ");
        int num = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNumber == num) {

                if (!r.isBooked) {

                    r.isBooked = true;

                    System.out.println("Processing payment...");
                    System.out.println("Payment successful!");
                    System.out.println("Room booked!");

                    return;
                }

                else {
                    System.out.println("Room already booked");
                    return;
                }
            }
        }

        System.out.println("Room not found");
    }

    static void cancelRoom() {

        System.out.print("Enter room number: ");
        int num = sc.nextInt();

        for (Room r : rooms) {

            if (r.roomNumber == num && r.isBooked) {

                r.isBooked = false;
                System.out.println("Booking cancelled");
                return;
            }
        }

        System.out.println("No booking found");
    }

    static void viewBookings() {

        System.out.println("\nBooked Rooms:");

        for (Room r : rooms) {

            if (r.isBooked) {
                System.out.println("Room " + r.roomNumber + " - " + r.category);
            }
        }
    }
}