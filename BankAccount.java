abstract class BankAccount {

    private String accountID;
    private String accountHolder;
    private double balance;

   
    public BankAccount(String accountID, String accountHolder, double balance) {

        this.accountID = accountID;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    
    public String getAccountID() {

        return accountID;
    }

    public String getAccountHolder() {

        return accountHolder;
    }

    public double getBalance() {

        return balance;
    }

   
    public void setAccountID(String accountID) {

        this.accountID = accountID;
    }

    public void setAccountHolder(String accountHolder) {

        this.accountHolder = accountHolder;
    }

    public void setBalance(double balance) {

        this.balance = balance;
    }

    
    public void deposit(double amount) {

        balance += amount;
    }

   
    public void withdraw(double amount) {

        if (amount > balance) {

            System.out.println("Insufficient funds. - BankAccount.java:58");
        }

        else {

            balance -= amount;
        }
    }

    
    public abstract void generateStatement();
}