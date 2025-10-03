package api;
import java.util.*;
import model.*;
import service.*;

public class HotelResource {
    public static Customer getCustomer(String email) {
        return CustomerService.getCustomer(email);
    }

    public static void createACustomer(String email, String firstName, String lastName) {
        CustomerService.addCustomer(email, firstName, lastName);
    }

    public static IRoom getRoom(String roomNumber) {
        return ReservationService.getARoom(roomNumber);
    }

    public static Reservation bookARoom(String customerEmail, IRoom room, Date checkInDate, Date checkOutDate) {
        Customer customer = getCustomer(customerEmail);
        if (customer != null) {
            return ReservationService.reserveARoom(customer, room, checkInDate, checkOutDate);
        }
        return null;
    }

    public static Collection<Reservation> getCustomersReservations(String customerEmail) {
        Customer customer = getCustomer(customerEmail);
        Collection<Reservation> customerReservations = new HashSet<>();
        if (customer != null) {
            for (Reservation reservation : ReservationService.getAllReservations()) {
                if (reservation.getCustomer().equals(customer)) {
                    customerReservations.add(reservation);
                }
            }
        }
        return customerReservations;
    }

    public static Collection<IRoom> findARoom(Date checkIn, Date checkout) {
        Collection<IRoom> rooms = ReservationService.findRooms(checkIn, checkout);
        return rooms;
    }

    public static HotelResource getInstance() {
        return new HotelResource();
    }
}
