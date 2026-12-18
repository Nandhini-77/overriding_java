class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) throws java.io.IOException {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance -= amount;
            return balance;
        } else {
            System.out.println("Minimum balance of 5000 must be maintained.");
            return balance;
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance + 50000 >= amount) {
            balance -= amount;
            return balance;
        } else {
            System.out.println("Overdraft limit exceeded!");
            return balance;
        }
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance -= amount;
            return balance;
        } else {
            System.out.println("Withdrawal limit exceeded!");
            return balance;
        }
    }
}

public class BankMain {
    public static void main(String[] args) {

        BankAccount account;

        account = new SavingsAccount(101, 20000);
        System.out.println("Savings Balance: " + account.withdraw(5000));

        account = new CurrentAccount(102, 10000);
        System.out.println("Current Balance: " + account.withdraw(30000));

        account = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior Citizen Balance: " + account.withdraw(16000));
    }
}