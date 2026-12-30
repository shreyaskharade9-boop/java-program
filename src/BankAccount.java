public class BankAccount {
    private double balance;

    BankAccount(double balance) {
        this.balance = balance;

    }

    void deposit(double amount) {
        if (amount > 0) {      //no negetive
            balance = balance + amount;
        }
    }

    void withdraw(double amount) {
        if (amount > balance) {
            balance = balance - amount;
            System.out.println("successful withdraw" + balance);


        } else {
            System.out.println("not enoungh balance");


        }
    }

    double getBalance() {
        return balance;
    }

    public static void main(String[] args) {
        
        BankAccount ac = new BankAccount(1000);
        ac.deposit(500);
        ac.withdraw(1500);
        ac.withdraw(100);
        ac.withdraw(-500);
        System.out.println(ac.getBalance());
    }
}
