public class Main {

    public static void main(String[] args) {

        
        CheckingAccount c1 =
                new CheckingAccount("CHK-001", "Alice", 1500, 500);

        CheckingAccount c2 =
                new CheckingAccount("CHK-002", "Bob", 200, 300);

        
        SavingsAccount s1 =
                new SavingsAccount("SAV-001", "Carol", 10000, 0.05);

        
        RetirementAccount r1 =
                new RetirementAccount("RET-001", "David",
                        85000, 0.04,
                        2020, 2026);

        RetirementAccount r2 =
                new RetirementAccount("RET-002", "Emma",
                        42000, 0.06,
                        2045, 2026);

        
        c2.withdraw(400);

        c2.withdraw(200);

        
        BankAccount[] accounts = {c1, c2, s1, r1, r2};

        
        for (BankAccount account : accounts) {

            account.generateStatement();

            if (account instanceof Taxable) {

                System.out.println(
                        "Estimated Taxes Owed: $"
                                + ((Taxable) account)
                                .calculateEstimatedTaxes()
                );
            }

            else {

                System.out.println("This account is taxexempt. - Main.java:51");
            }

            System.out.println("");
        }
    }
}