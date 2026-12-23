public class Customer {

    private String customerId;
    private String customerName;
    private String phoneNumber;
    private String email;
    private String address;

    // Constructor
    public Customer(String customerId, String customerName,
                    String phoneNumber, String email, String address) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    // Getter methods
    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    // Update customer details
    public void updateDetails(String customerName,
                              String phoneNumber,
                              String email,
                              String address) {

        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.address = address;
    }

    // Display customer information
    public void displayCustomer() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("Address: " + address);
        System.out.println("----------------------------");
    }
}