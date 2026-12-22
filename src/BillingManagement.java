import java.util.ArrayList;

public class BillingManagement {
    private ArrayList<Billing> bills = new ArrayList<>();

    public boolean generateBill(int billId, Booking booking) {
        if (booking == null) {
            System.out.println("Invalid booking.");
            return false;
        }

        for (Billing bill : bills) {
            if (bill.getBillId() == billId) {
                System.out.println("Bill ID already exists.");
                return false;
            }
        }

        Billing bill = new Billing(billId, booking);
        bills.add(bill);

        System.out.println("Bill generated successfully!");
        bill.displayBill();
        return true;
    }

    public Billing searchBill(int billId) {
        for (Billing bill : bills) {
            if (bill.getBillId() == billId) {
                return bill;
            }
        }

        System.out.println("Bill not found.");
        return null;
    }

    public void displayAllBills() {
        if (bills.isEmpty()) {
            System.out.println("No bills found.");
            return;
        }

        for (Billing bill : bills) {
            bill.displayBill();
        }
    }

    public boolean makePayment(int billId) {
        Billing bill = searchBill(billId);

        if (bill == null) {
            return false;
        }

        if (bill.isPaid()) {
            System.out.println("Bill is already paid.");
            return false;
        }

        bill.markAsPaid();
        return true;
    }
}