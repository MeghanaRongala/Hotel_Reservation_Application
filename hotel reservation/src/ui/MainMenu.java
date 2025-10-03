package ui;
import api.*;
import model.*;
import java.util.*;
import java.text.*;
import static service.ReservationService.handleReservationWithRecommendations;
import static ui.AdminMenu.displayAdminMenu;

public class MainMenu {
    private static final Scanner scanner = new Scanner(System.in);
    public static final HotelResource hotelResource = HotelResource.getInstance();
    private static final AdminResource adminResource = AdminResource.getInstance();

    public static void displayMainMenu() {
        String userInput;
        do {
            System.out.println("\nWelcome to the Hotel Reservation Application");
            System.out.println("--------------------------------------------------");
            System.out.println("1. Find and reserve a room");
            System.out.println("2. See my reservations");
            System.out.println("3. Create an account");
            System.out.println("4. Admin menu");
            System.out.println("5. Exit");
            System.out.println("--------------------------------------------------");
            System.out.print("Please select a number for the menu option: ");
            userInput = scanner.nextLine();

            switch (userInput) {
                case "1":
                    findAndReserveRoom();
                    break;
                case "2":
                    seeMyReservations();
                    break;
                case "3":
                    createAccount();
                    break;
                case "4":
                    displayAdminMenu();
                    break;
                case "5":
                    System.out.println("Thank you for using the Hotel Reservation Application. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please select a number between 1 and 5.");
            }
        } while (!userInput.equals("5"));
    }
    private static void findAndReserveRoom() {
        Date checkInDate = null;
        Date checkOutDate = null;
        try {
            System.out.print("Enter Check-In Date (dd/MM/yyyy): ");
            checkInDate = getInputDate();
            System.out.print("Enter Check-Out Date (dd/MM/yyyy): ");
            checkOutDate = getInputDate();
            if (checkOutDate.before(checkInDate)) {
                System.out.println("Error: Check-Out date must be after Check-In date.");
                return;
            }
            Collection<IRoom> availableRooms = hotelResource.findARoom(checkInDate, checkOutDate);
            String customerEmail = null;
            if (availableRooms.isEmpty()) {
                handleReservationWithRecommendations(checkInDate, checkOutDate, customerEmail);
            } else {
                System.out.println("Available Rooms:");
                for (IRoom room : availableRooms) {
                    System.out.println(room);
                }
                System.out.print("Would you like to book a room? (y/n): ");
                String bookRoom = scanner.nextLine();
                if (bookRoom.equalsIgnoreCase("y")) {
                    System.out.print("Enter your email (format: name@domain.com): ");
                    customerEmail = scanner.nextLine();
                    if (hotelResource.getCustomer(customerEmail) == null) {
                        System.out.println("No account found with this email. Please create an account first.");
                        return;
                    }
                    System.out.print("Enter Room Number to reserve: ");
                    String roomNumber = scanner.nextLine();
                    IRoom room = hotelResource.getRoom(roomNumber);
                    if (room == null) {
                        System.out.println("Room number not found.");
                        return;
                    }
                    Reservation reservation = hotelResource.bookARoom(customerEmail, room, checkInDate, checkOutDate);
                    System.out.println("Reservation successful!");
                    System.out.println(reservation);
                }
            }
        } catch (ParseException e) {
            System.out.println("Invalid date format. Please enter the date in dd/MM/yyyy format.");
        }
    }

    private static void seeMyReservations() {
        System.out.print("Enter your email (format: name@domain.com): ");
        String customerEmail = scanner.nextLine();
        Collection<Reservation> reservations = hotelResource.getCustomersReservations(customerEmail);
        if (reservations == null || reservations.isEmpty()) {
            System.out.println("No reservations found for this account.");
        } else {
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
    }
    private static void createAccount() {
        System.out.print("Enter Email (format: name@domain.com): ");
        String email = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        try {
            hotelResource.createACustomer(email, firstName, lastName);
            System.out.println("Account created successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    private static Date getInputDate() throws ParseException {
        String dateInput = scanner.nextLine();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        dateFormat.setLenient(false);
        return dateFormat.parse(dateInput);
    }
}
