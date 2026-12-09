
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

class Room {

    int roomNumber;
    String category;
    double price;

    Room(int roomNumber, String category, double price) {
        this.roomNumber = roomNumber;
        this.category = category;
        this.price = price;
    }
}

class Booking {

    int bookingId;
    String customerName;
    int roomNumber;
    String category;
    int days;
    double totalAmount;

    Booking(int bookingId, String customerName,
            int roomNumber, String category,
            int days, double totalAmount) {

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.category = category;
        this.days = days;
        this.totalAmount = totalAmount;
    }

    void displayBooking() {
        System.out.println("\nBooking ID: " + bookingId);
        System.out.println("Customer: " + customerName);
        System.out.println("Room Number: " + roomNumber);
        System.out.println("Room Category: " + category);
        System.out.println("Days: " + days);
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Payment Status: Paid");
    }
}

public class HotelReservationSystem {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();

    static int nextBookingId = 101;

    static final String FILE_NAME = "bookings.txt";

    // Add hotel rooms
    static void initializeRooms() {

        rooms.add(new Room(101, "Standard", 1500));
        rooms.add(new Room(102, "Standard", 1500));

        rooms.add(new Room(201, "Deluxe", 2500));
        rooms.add(new Room(202, "Deluxe", 2500));

        rooms.add(new Room(301, "Suite", 4000));
        rooms.add(new Room(302, "Suite", 4000));
    }

    // Check room availability
    static boolean isAvailable(int roomNumber) {

        for (Booking b : bookings) {
            if (b.roomNumber == roomNumber) {
                return false;
            }
        }

        return true;
    }

    // Display available rooms
    static void displayRooms() {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        boolean found = false;

        for (Room r : rooms) {

            if (isAvailable(r.roomNumber)) {

                System.out.println(
                    "Room: " + r.roomNumber +
                    " | Category: " + r.category +
                    " | Price: Rs. " + r.price
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    // Search rooms by category
    static void searchRooms() {

        System.out.println("\n1. Standard");
        System.out.println("2. Deluxe");
        System.out.println("3. Suite");

        System.out.print("Select room category: ");
        int choice = sc.nextInt();
        sc.nextLine();

        String category;

        switch (choice) {
            case 1: category = "Standard"; break;
            case 2: category = "Deluxe"; break;
            case 3: category = "Suite"; break;
            default:
                System.out.println("Invalid category!");
                return;
        }

        boolean found = false;

        for (Room r : rooms) {

            if (r.category.equals(category)
                    && isAvailable(r.roomNumber)) {

                System.out.println(
                    "Room: " + r.roomNumber +
                    " | Price: Rs. " + r.price
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available in this category.");
        }
    }

    // Book a room
    static void bookRoom() {

        displayRooms();

        System.out.print("\nEnter room number: ");
        int roomNumber = sc.nextInt();
        sc.nextLine();

        Room selectedRoom = null;

        for (Room r : rooms) {
            if (r.roomNumber == roomNumber) {
                selectedRoom = r;
                break;
            }
        }

        if (selectedRoom == null ||
                !isAvailable(roomNumber)) {

            System.out.println("Invalid or unavailable room!");
            return;
        }

        System.out.print("Enter customer name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty() || name.contains("|")) {
            System.out.println("Invalid customer name!");
            return;
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        sc.nextLine();

        if (days <= 0) {
            System.out.println("Invalid number of days!");
            return;
        }

        double total = selectedRoom.price * days;

        System.out.println("\n===== BOOKING DETAILS =====");
        System.out.println("Customer: " + name);
        System.out.println("Room: " + roomNumber);
        System.out.println("Category: " + selectedRoom.category);
        System.out.println("Total Amount: Rs. " + total);

        System.out.print("\nConfirm payment? (yes/no): ");
        String payment = sc.nextLine();

        if (payment.equalsIgnoreCase("yes")) {

            System.out.println("Payment successful!");

            Booking b = new Booking(
                nextBookingId++,
                name,
                roomNumber,
                selectedRoom.category,
                days,
                total
            );

            bookings.add(b);

            saveBookings();

            System.out.println("Room booked successfully!");
            System.out.println("Your Booking ID: " + b.bookingId);

        } else {
            System.out.println("Booking cancelled. No payment made.");
        }
    }

    // View all bookings
    static void viewBookings() {

        System.out.println("\n===== ALL BOOKINGS =====");

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        for (Booking b : bookings) {
            b.displayBooking();
            System.out.println("-----------------------");
        }
    }

    // Cancel booking
    static void cancelBooking() {

        System.out.print("Enter Booking ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        for (Booking b : bookings) {

            if (b.bookingId == id) {

                bookings.remove(b);
                saveBookings();

                System.out.println("Booking cancelled successfully!");
                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    // Save bookings in file
    static void saveBookings() {

        try (PrintWriter writer =
                new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Booking b : bookings) {

                writer.println(
                    b.bookingId + "|" +
                    b.customerName + "|" +
                    b.roomNumber + "|" +
                    b.category + "|" +
                    b.days + "|" +
                    b.totalAmount
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving bookings.");
        }
    }

    // Load bookings from file
    static void loadBookings() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                if (data.length == 6) {

                    Booking b = new Booking(
                        Integer.parseInt(data[0]),
                        data[1],
                        Integer.parseInt(data[2]),
                        data[3],
                        Integer.parseInt(data[4]),
                        Double.parseDouble(data[5])
                    );

                    bookings.add(b);

                    if (b.bookingId >= nextBookingId) {
                        nextBookingId = b.bookingId + 1;
                    }
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading booking records.");
        }
    }

    // Main method
    public static void main(String[] args) {

        initializeRooms();
        loadBookings();

        while (true) {

            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Search Rooms");
            System.out.println("3. Book a Room");
            System.out.println("4. View All Bookings");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    displayRooms();
                    break;

                case 2:
                    searchRooms();
                    break;

                case 3:
                    bookRoom();
                    break;

                case 4:
                    viewBookings();
                    break;

                case 5:
                    cancelBooking();
                    break;

                case 6:
                    System.out.println("Thank you for using our hotel system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
