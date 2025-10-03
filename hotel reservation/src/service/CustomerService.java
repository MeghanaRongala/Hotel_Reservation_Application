package service;
import model.*;
import java.util.*;

public class CustomerService {
    private static final Collection<Customer> customers = new HashSet<>();
    public CustomerService() {}
    private static class SingletonHelper {
        private static final CustomerService INSTANCE = new CustomerService();
    }
    public static CustomerService getInstance() {
        return SingletonHelper.INSTANCE;
    }
    public static void addCustomer(String email, String firstName, String lastName) {
        customers.add(new Customer(email, firstName, lastName));
    }
    public static Customer getCustomer(String email) {
        for (Customer customer : customers) {
            if (customer.getEmail().equals(email)) {
                return customer;
            }
        }
        return null;
    }
    public static Collection<Customer> getAllCustomers() {
        return customers;
    }
}
