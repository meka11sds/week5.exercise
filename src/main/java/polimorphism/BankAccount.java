package polimorphism;

class BankAccount {
    protected double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount + ", New balance: " + balance);
    }

    void withdraw(double amount) {
        System.out.println("Generic withdrawal. Current balance: " + balance);
    }

    double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    SavingsAccount(double balance) {
        super(balance);
    }

    void withdraw(double amount) {
        if (amount > 1000) {
            System.out.println("Withdrawal limit for SavingsAccount is 1000.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance -= amount;
            System.out.println("SavingsAccount withdrawal: " + amount + ", New balance: " + balance);
        }
    }
}

class CheckingAccount extends BankAccount {
    CheckingAccount(double balance) {
        super(balance);
    }

    void withdraw(double amount) {
        double fee = amount * 0.02; // 2% комиссия
        double total = amount + fee;
        if (total > balance) {
            System.out.println("Insufficient funds including fee!");
        } else {
            balance -= total;
            System.out.println("CheckingAccount withdrawal: " + amount + ", Fee: " + fee + ", New balance: " + balance);
        }
    }
}
