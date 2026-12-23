import java.util.ArrayList;

public class CustomerManagement {

    private ArrayList<Customer> customers = new ArrayList<>();

    // Register a new customer
    public boolean addCustomer(Customer customer) {

        if (customer == null ||
            customer.getCustomerId() == null ||
            customer.getCustomerId().trim().isEmpty()) {

            System.out.println("Invalid customer details.");
            return false;
        }

        if (findCustomer(customer.getCustomerId()) != null) {
            System.out.println("Customer ID already exists!");
            return false;
        }

        customers.add(customer);

        System.out.println("Customer registered successfully!");
        return true;
    }

    // Display all customers
    public void displayAllCustomers() {

        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        System.out.println("\n--- Customer Details ---");

        for (Customer customer : customers) {
            customer.displayCustomer();
        }
    }

    // Search customer using ID
    public Customer findCustomer(String customerId) {

        for (Customer customer : customers) {

            if (customer.getCustomerId().equalsIgnoreCase(customerId)) {
                return customer;
            }
        }

        return null;
    }

    // Update customer information
    public boolean updateCustomer(String customerId,
                                  String name,
                                  String phone,
                                  String email,
                                  String address) {

        Customer customer = findCustomer(customerId);

        if (customer == null) {
            System.out.println("Customer not found!");
            return false;
        }

        customer.updateDetails(name, phone, email, address);

        System.out.println("Customer details updated successfully!");
        return true;
    }

    // Delete customer
    public boolean deleteCustomer(String customerId) {

        Customer customer = findCustomer(customerId);

        if (customer == null) {
            System.out.println("Customer not found!");
            return false;
        }

        customers.remove(customer);

        System.out.println("Customer deleted successfully!");
        return true;
    }
}