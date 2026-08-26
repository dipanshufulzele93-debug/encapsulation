/*Design a 'BankAccount' class with private attributes for account number and balance. 
Implement public getter and setter methods to access and modify the balance, 
with validation to prevent negative balances. 
This exercise will help you understand the principles of encapsulation and data hiding
*/
class BankAccount {
    // Private attributes - data hiding
    private String accountNumber;
    private double balance;

    // Constructor
    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;

        if (balance >= 0) {
            this.balance = balance;
        } else {
            this.balance = 0;
            System.out.println("Balance cannot be negative.");
        }
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // Getter for balance
    public double getBalance() {
        return balance;
    }

    // Setter for balance with validation
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Balance cannot be negative.");
        }
    }
}

// Main class
public class main_encapsulation {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("BA101", 5000);

        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());

        // Changing balance
        account.setBalance(7500);
        System.out.println("New Balance: " + account.getBalance());

        // Trying to set negative balance
        account.setBalance(-1000);
        System.out.println("Final Balance: " + account.getBalance());
    }
}