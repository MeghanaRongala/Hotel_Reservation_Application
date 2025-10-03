package api;
import java.util.*;
import model.*;
import service.*;

public class AdminResource {
    private static final CustomerService customerService = new CustomerService();
    public static final ReservationService reservationService = new ReservationService();

    public static Customer getCustomer(String email) {
        return customerService.getCustomer(email);
    }

    public static void addRoom(List<IRoom> rooms) {
        for (IRoom room : rooms) {
            ReservationService.addRoom(room);
        }
    }

    public static Collection<IRoom> getAllRooms() {
        return reservationService.findRooms(null, null);
    }

    public static Collection<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    public static Collection<Reservation> displayAllReservations() {
        for (Customer customer : getAllCustomers()) {
            Collection<Reservation> reservations = reservationService.printAllReservations();
            for (Reservation reservation : reservations) {
                System.out.println(reservation);
            }
        }
        return reservationService.printAllReservations();
    }

    public static AdminResource getInstance() {
        return new AdminResource();
    }
}
