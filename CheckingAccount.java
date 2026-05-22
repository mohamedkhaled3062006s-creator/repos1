class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    
    public CheckingAccount(String accountID, String accountHolder,
                           double balance, double overdraftLimit) {

        super(accountID, accountHolder, balance);

        this.overdraftLimit = overdraftLimit;
    }

    
    @Override
    public void withdraw(double amount) {

        if (getBalance() - amount < -overdraftLimit) {

            System.out.println("Withdrawal denied. Overdraft limit exceeded. - CheckingAccount.java:20");
        }

        else {

            setBalance(getBalance() - amount);
        }
    }

    
    @Override
    public void generateStatement() {

        System.out.println(
                "Checking Account Statement for "
                        + getAccountHolder()
                        + ". Current Balance: $"
                        + getBalance()
                        + ". Overdraft Limit: $"
                        + overdraftLimit
        );
    }
}