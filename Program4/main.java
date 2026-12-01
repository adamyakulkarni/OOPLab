import transaction.Account;
import reports.TransactionReport;

public class MainApp {
    public static void main(String[] args) {
        Account acc = new Account(1001, 5000);
        TransactionReport report = new TransactionReport();

        acc.deposit(1500);
        report.generateReport(acc, "Deposit of Rs 1500");

        acc.withdraw(2000);
        report.generateReport(acc, "Withdrawal of Rs 2000");
    }
}
