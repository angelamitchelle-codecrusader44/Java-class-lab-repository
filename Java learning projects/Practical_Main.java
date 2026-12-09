public class Practical_Main {
    public static void main(String[] args) {
        // Parameterised constructor
        BankAccount account1 = new BankAccount("ACC001", "Angela Onyango", "Savings", 5000.0);
        // Default constructor + setters
        BankAccount account2 = new BankAccount();
        account2.setAccountHolder("John Doe");
        account2.setAccountType("Current");

        account1.displayAccountDetails();
        account2.displayAccountDetails();

        // Getters
        System.out.println(account1.getAccountHolder() + " has " + account1.getBalance());

        // Valid transactions
        account1.deposit(1500.0);
        account1.withdraw(2000.0);

        // Invalid transactions
        account1.deposit(-100.0);      // negative deposit
        account1.withdraw(-50.0);      // negative withdrawal
        account1.withdraw(100000.0);   // more than balance
        account2.setAccountType("Fixed"); // invalid type

        // Invalid initial balance, rejected by the constructor
        try {
            new BankAccount("ACC003", "Jane", "Savings", -100.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        account1.displayAccountDetails();
    }
}