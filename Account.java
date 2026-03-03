public class Account {
    private static int counter = 1000;
    private int accountNumber;
    private double balance;

    public Account() {
        this.accountNumber = counter++;
        this.balance = 0;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public void transfer(Account target, double amount) {
        if (withdraw(amount)) {
            target.deposit(amount);
        }
    }

    public String toString() {
        return "Account No: " + accountNumber +
        " | Balance: " + balance;
    }
}