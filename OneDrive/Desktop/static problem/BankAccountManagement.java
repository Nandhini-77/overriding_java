class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int number, double amount) {
        accountNumber = number;
        balance = amount;
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: Rs." + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("--------------------------");
    }

    static void calculateInterest(BankAccount account) {
        double interest = account.balance * interestRate / 100;
        System.out.println("Interest for Account " + account.accountNumber + ": Rs." + interest);
    }
}

public class BankAccountManagement {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("INITIAL ACCOUNT DETAILS");
        a1.displayDetails();
        a2.displayDetails();

        System.out.println("INTEREST BEFORE REVISION");
        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);

        // Changing common interest rate
        BankAccount.interestRate = 8.0;

        System.out.println("\nAFTER INTEREST RATE REVISION");

        a1.displayDetails();
        a2.displayDetails();

        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);
    }
}