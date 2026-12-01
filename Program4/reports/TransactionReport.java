package reports;

import transaction.Account;

public class TransactionReport {
    public void generateReport(Account acc, String lastAction) {
        System.out.println("\nTransaction Report:");
        System.out.println("Account Number: " + acc.accountNumber);
        System.out.println("Last Operation: " + lastAction);
        System.out.println("Current Balance: " + acc.balance);
    }
}
