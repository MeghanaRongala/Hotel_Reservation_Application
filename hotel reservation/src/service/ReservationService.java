package service;
import model.*;
import java.util.*;
import static service.CustomerService.getCustomer;
import static ui.MainMenu.hotelResource;

public class ReservationService {
    private static final ReservationService instance = new ReservationService();
    private static final Collection<Reservation> reservations = new HashSet<>();
    private static final Collection<IRoom> rooms = new HashSet<>();
    public ReservationService() {}
    public static ReservationService getInstance() {
        return instance;
    }
    public static void addRoom(IRoom room) {
        rooms.add(room);
    }
    public static IRoom getARoom(String roomNumber) {
        for (IRoom room : rooms) {
            if (room.getRoomNumber().equals(roomNumber)) {
                return room;
            }
        }
        return null;
    }
    public static Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        if (isRoomAvailable(room, checkInDate, checkOutDate)) {
            Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
            reservations.add(reservation);
            return reservation;
        } else {
            System.out.println("Error: Room " + room.getRoomNumber() + " is already booked for the selected dates.");
            return null;
        }
    }
    private static boolean isRoomAvailable(IRoom room, Date checkInDate, Date checkOutDate) {
        for (Reservation reservation : reservations) {
            if (reservation.getRoom().equals(room) && datesOverlap(checkInDate, checkOutDate, reservation.getCheckInDate(), reservation.getCheckOutDate())) {
                return false;
            }
        }
        return true;
    }
    private static boolean datesOverlap(Date start1, Date end1, Date start2, Date end2) {
        return start1.before(end2) && start2.before(end1);
    }
    public static Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        Collection<IRoom> availableRooms = new HashSet<>(rooms);
        for (Reservation reservation : reservations) {
            if (datesOverlap(checkInDate, checkOutDate, reservation.getCheckInDate(), reservation.getCheckOutDate())) {
                availableRooms.remove(reservation.getRoom());
            }
        }
        return availableRooms;
    }
    private static Date addSevenDays(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, 7);
        return calendar.getTime();
    }
    public static void handleReservationWithRecommendations(Date checkInDate, Date checkOutDate, String customerEmail) {
        Collection<IRoom> availableRooms = findRooms(checkInDate, checkOutDate);
        Customer customer = getCustomer(customerEmail);
        if (availableRooms.isEmpty()) {
            System.out.println("No rooms available for the selected dates.");
            Date newCheckInDate = addSevenDays(checkInDate);
            Date newCheckOutDate = addSevenDays(checkOutDate);
            System.out.println("Would you like to check availability for the dates " + newCheckInDate + " to " + newCheckOutDate + "? (y/n): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("y")) {
                availableRooms = findRooms(newCheckInDate, newCheckOutDate);
                if (availableRooms.isEmpty()) {
                    System.out.println("No rooms available for the new dates.");
                } else {
                    System.out.println("Available rooms for the new dates:");
                    for (IRoom room : availableRooms) {
                        System.out.println(room);
                    }
                    System.out.println("Would you like to book a room? (y/n): ");
                    String bookResponse = scanner.nextLine();
                    if (bookResponse.equalsIgnoreCase("y")) {
                        System.out.println("Enter room number to reserve: ");
                        String roomNumber = scanner.nextLine();
                        IRoom selectedRoom = getARoom(roomNumber);
                        if (selectedRoom != null) {
                            System.out.println("Enter customer email:");
                            customerEmail=scanner.nextLine();
                            if (hotelResource.getCustomer(customerEmail) != null) {
                                Reservation reservation = reserveARoom(customer, selectedRoom, newCheckInDate, newCheckOutDate);
                                if (reservation != null) {
                                    System.out.println("Reservation successful!");
                                    System.out.println(reservation);
                                }
                            } else {
                                System.out.println("Customer not found.");
                            }
                        } else {
                            System.out.println("Room not found.");
                        }
                    } else {
                        System.out.println("Operation exited.");
                    }
                }
            } else {
                System.out.println("Operation exited.");
            }
        } else {
            System.out.println("Available rooms for the selected dates:");
            for (IRoom room : availableRooms) {
                System.out.println(room);
            }
            System.out.println("Would you like to book a room? (y/n): ");
            Scanner scanner = new Scanner(System.in);
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("y")) {
                System.out.println("Enter room number to reserve: ");
                String roomNumber = scanner.nextLine();
                IRoom selectedRoom = getARoom(roomNumber);
                if (selectedRoom != null) {
                    //Customer customer = getCustomerByEmail(customerEmail);
                    if (customer != null) {
                        Reservation reservation = reserveARoom(customer, selectedRoom, checkInDate, checkOutDate);
                        if (reservation != null) {
                            System.out.println("Reservation successful!");
                            System.out.println(reservation);
                        }
                    } else {
                        System.out.println("Customer not found.");
                    }
                } else {
                    System.out.println("Room not found.");
                }
            } else {
                System.out.println("Operation exited.");
            }
        }
    }
    private static Customer getCustomerByEmail(String email) {
        for (Customer customer : CustomerService.getAllCustomers()) {
            if (customer.getEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }
    public static Collection<Reservation> getAllReservations() {
        return reservations;
    }
    public Collection<Reservation> printAllReservations() {
        for (Reservation reservation : reservations) {
            System.out.println(reservation);
        }
        return null;
    }
}


