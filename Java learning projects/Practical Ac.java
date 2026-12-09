class BankAccount{
    private int accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    BankAccount(int accountNumber, String accountHolder, String accountType, double balance){
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        setBalance(balance);
    }

    void setBalance(double balance){
        if (balance >= 0){
            this.balance = balance;
            System.out.println("Valid Balance");
        } else {
            System.out.println("Invalid Balance");
        }
    }

    void deposit(double amount){
        if (amount > 0){
            balance += amount;
            System.out.println("Deposit Successful. New Balance: " + balance);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    void withdraw(double amount){
        if (amount > 0 && amount <= balance){
            balance -= amount;
            System.out.println("Withdrawal Successful. New Balance: " + balance);
        } else {
            System.out.println("Invalid Withdrawal Amount");
        }
    }

    void displayAccountDetails(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
    }
}