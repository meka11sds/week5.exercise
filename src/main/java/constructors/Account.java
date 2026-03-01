package constructors;

public class Account {
    String accountNumber;
    double balance;

    public Account(String accountNumber, double balance) {

        if (accountNumber == null || accountNumber.isEmpty()) {
            System.out.println("Error: Account number cannot be null or empty.");
        } else {
            this.accountNumber = accountNumber;
        }

        if (balance < 0) {
            System.out.println("Error: Balance cannot be negative.");
        } else {
            this.balance = balance;
        }
    }
    public void print() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}