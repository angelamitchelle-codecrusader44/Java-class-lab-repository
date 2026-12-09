public class BankAccount {

    private String accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    // 1. Default constructor
    public BankAccount() {
        this.accountNumber = "N/A";
        this.accountHolder = "Unknown";
        this.accountType = "Savings";
        this.balance = 0.0;
    }

    // 2. Parameterised constructor (enforces the business rules)
    public BankAccount(String accountNumber, String accountHolder,
                       String accountType, double balance) {
        if (accountNumber == null || accountNumber.isBlank())
            throw new IllegalArgumentException("Account number cannot be empty.");
        if (accountHolder == null || accountHolder.isBlank())
            throw new IllegalArgumentException("Account holder cannot be empty.");
        if (!accountType.equalsIgnoreCase("Savings") && !accountType.equalsIgnoreCase("Current"))
            throw new IllegalArgumentException("Account type must be Savings or Current.");
        if (balance < 0)
            throw new IllegalArgumentException("Initial balance cannot be negative.");

        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    // 3. Getters
    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public String getAccountType()   { return accountType; }
    public double getBalance()       { return balance; }

    // 4. Setters where necessary (no setter for accountNumber or balance:
    //    the number is unique, and balance changes only via deposit/withdraw)
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank())
            System.out.println("Invalid account holder");
        else
            this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        if (accountType.equalsIgnoreCase("Savings") || accountType.equalsIgnoreCase("Current"))
            this.accountType = accountType;
        else
            System.out.println("Account type must be Savings or Current");
    }

    // 5. Deposit
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful. New balance: " + balance);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    // 6. Withdraw
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient funds");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        }
    }

    // 7. Display details
    public void displayAccountDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Type: " + accountType);
        System.out.println("Balance: " + balance);
        System.out.println("---------------------------");
    }
}