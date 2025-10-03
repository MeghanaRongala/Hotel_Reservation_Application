package ui;
import java.util.*;
import model.*;
import api.*;

public class AdminMenu {
    private static final AdminResource adminResource = AdminResource.getInstance();
    private static final Scanner scanner = new Scanner(System.in);

    public static void displayAdminMenu() {
        String userInput;
        do {
            System.out.println("\nAdmin Menu");
            System.out.println("--------------------------------------------");
            System.out.println("1. See all Customers");
            System.out.println("2. See all Rooms");
            System.out.println("3. See all Reservations");
            System.out.println("4. Add a Room");
            System.out.println("5. Back to Main Menu");
            System.out.println("--------------------------------------------");
            System.out.print("Please select a number for the menu option: ");
            userInput = scanner.nextLine();

            switch (userInput) {
                case "1":
                    displayAllCustomers();
                    break;
                case "2":
                    displayAllRooms();
                    break;
                case "3":
                    displayAllReservations();
                    break;
                case "4":
                    addRoom();
                    break;
                case "5":
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println("Invalid option. Please select a number between 1 and 5.");
            }
        } while (!userInput.equals("5"));
    }

    private static void displayAllCustomers() {
        Collection<Customer> customers = adminResource.getAllCustomers();
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
        } else {
            customers.forEach(System.out::println);
        }
    }

    private static void displayAllRooms() {
        Collection<IRoom> rooms = adminResource.getAllRooms();
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
        } else {
            rooms.forEach(System.out::println);
        }
    }
    private static void displayAllReservations() {
        adminResource.displayAllReservations();
    }
    private static void addRoom() {
        System.out.print("Enter room number: ");
        String roomNumber = scanner.nextLine();

        System.out.print("Enter price per night: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Enter room type (1 for SINGLE, 2 for DOUBLE): ");
        int roomTypeInput = Integer.parseInt(scanner.nextLine());
        RoomType roomType = (roomTypeInput == 1) ? RoomType.SINGLE : RoomType.DOUBLE;

        IRoom room = new Room(roomNumber, price, roomType);
        List<IRoom> rooms = new ArrayList<>();
        rooms.add(room);
        adminResource.addRoom(rooms);
        System.out.println("Room added successfully!");
        System.out.print("Would you like to add another room? (y/n): ");
        String another = scanner.nextLine();
        if (another.equalsIgnoreCase("y")) {
            addRoom();
        }
    }
}
