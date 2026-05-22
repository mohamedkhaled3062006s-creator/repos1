class SavingsAccount extends BankAccount implements Taxable {

    private double annualInterestRate;

    public SavingsAccount(String accountID, String accountHolder,
                          double balance, double annualInterestRate) {

        super(accountID, accountHolder, balance);

        this.annualInterestRate = annualInterestRate;
    }

    
    @Override
    public void generateStatement() {

        System.out.println(
                "Savings Account Statement for "
                        + getAccountHolder()
                        + ". Current Balance: $"
                        + getBalance()
                        + ". Interest Rate: "
                        + (annualInterestRate * 100)
                        + "%"
        );
    }

    
    @Override
    public double calculateEstimatedTaxes() {

        return (getBalance() * annualInterestRate) * 0.15;
    }
}