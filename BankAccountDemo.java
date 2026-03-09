class BankAccount {

    double balance = 0;

     Deposit method
    void deposit(double amount) {
        balance = balance + amount;
        System.out.println(Deposited  + amount);
    }

     Withdraw method
    void withdraw(double amount) {
        if (amount = balance) {
            balance = balance - amount;
            System.out.println(Withdrawn  + amount);
        } else {
            System.out.println(Insufficient Balance);
        }
    }

     Show balance
    void showBalance() {
        System.out.println(Current Balance  + balance);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        account.deposit(1000);
        account.showBalance();

        account.withdraw(400);
        account.showBalance();
    }
}