package bank;

import java.util.ArrayList;

public class BankManager {

    public static void main(String[] args) {

        // Polymorphism: Parent reference
        ArrayList<BankAccount> accounts = new ArrayList<>();

        BankAccount savings = new SavingsAccount("12345", "Khushi", 0.02);
        BankAccount checking = new CheakingAccount("67890", "Khushi", 500);

        accounts.add(savings);
        accounts.add(checking);

        // Transactions
        savings.deposit(200);
        checking.withdraw(100); // overdraft

        // Apply interest using casting
        if (savings instanceof SavingsAccount) {
            ((SavingsAccount) savings).applyInterest();
        }

        // Display account details
        System.out.println("\n--- Account Details ---");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}
