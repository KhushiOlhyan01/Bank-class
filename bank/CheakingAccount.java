package bank;
public class CheakingAccount extends BankAccount {

    private double overdraftLimit;

    // Constructor
    public CheakingAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
        super(accountNumber, accountHolderName);
        this.overdraftLimit = overdraftLimit;
    }

    // Override withdraw method
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive");
            return;
        }

        double newBalance = getBalance() - amount;

        if (newBalance >= -overdraftLimit) {
            setBalance(newBalance);
            if (newBalance < 0) {
                System.out.println("Overdraft used! Current balance: $" + newBalance);
            }
        } else {
            System.out.println("Overdraft limit exceeded!");
        }
    }

    // Override abstract method
    @Override
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber()
                + ", Balance: $" + String.format("%.2f", getBalance())
                + ", Limit: $" + overdraftLimit;
    }
}
