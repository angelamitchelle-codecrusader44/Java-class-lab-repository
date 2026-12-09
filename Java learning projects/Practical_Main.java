public class Practical_Main {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount();
        account1.setBalance(5000.0);
        account1.displayAccountDetails();
        account1.deposit(1500.0);
        account1.withdraw(2000.0);
        BankAccount account2 = new BankAccount();
        account2.setBalance(-100.0);
        account2.displayAccountDetails();
        account2.setBalance(1000.0);
        account2.displayAccountDetails();
        getDetails(account1);
        getDetails(account2);
        setBalance(account1, 3000.0);
        setBalance(account2, -500.0);
    }

    private static void getDetails(BankAccount account) {
        account.displayAccountDetails();
    }

    private static void setBalance(BankAccount account, double balance) {
        account.setBalance(balance);
    }
}