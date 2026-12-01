package transaction;

public class Account {
    public int accountNumber;
    public double balance;

    public Account(int accountNumber, double initialBalance) {
        this.accountNumber=accountNumber;
        this.balance=initialBalance;
    }

    public void deposit(double amount) {
        if(amount>0) {
            balance+=amount;
            System.out.println("Deposited Rs. " + amount + " into Account " + accountNumber);
        } 
        else 
        {
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount) {
        if (amount>0 && amount<=balance) {
            balance-=amount;
            System.out.println("Withdrew Rs " + amount + " from Account " + accountNumber);
        } else {
            System.out.println("Withdrawal failed: insufficient balance or invalid amount");
        }
    }
}
