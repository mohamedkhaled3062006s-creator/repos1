class RetirementAccount extends SavingsAccount {

    private int targetRetirementYear;
    private int currentYear;

    public RetirementAccount(String accountID, String accountHolder,
                             double balance, double annualInterestRate,
                             int targetRetirementYear, int currentYear) {

        super(accountID, accountHolder, balance, annualInterestRate);
        this.targetRetirementYear = targetRetirementYear;
        this.currentYear = currentYear;
    }

    @Override
    public void generateStatement() {

        System.out.println(
                "Retirement Account for "
                        + getAccountHolder()
                        + ". Balance: $"
                        + getBalance()
                        + ". Target Retirement: "
                        + targetRetirementYear
        );
    }

    @Override
    public double calculateEstimatedTaxes() {

        if (currentYear < targetRetirementYear) {
            return 0.0;
        } else {
            return super.calculateEstimatedTaxes() + 500;
        }
    }
}