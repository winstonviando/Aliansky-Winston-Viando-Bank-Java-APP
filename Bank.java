
import java.util.ArrayList;

public class Bank {
    private ArrayList<Customer> customers;

    public Bank() {
        customers = new ArrayList<>();
    }

    public void addCustomer(String first, String last) {
        customers.add(new Customer(first, last));
    }

    public Customer findCustomer(String firstName) {
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(firstName)) {
                return c;
            }
        }
        return null;
    }

    public void deleteCustomer(String firstName) {
        Customer c = findCustomer(firstName);
        if (c != null) {
            customers.remove(c);
        }
    }

    public void displayCustomers() {
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    public Account findAccount(int accountNumber) {
        for (Customer c : customers) {
            for (Account a : c.getAccounts()) {
                if (a.getAccountNumber() == accountNumber) {
                    return a;
                }
            }
        }
        return null;
    }
}