class Account {
    static int nextAccNo = 1001;

    int accNo;
    String name;
    String type;
    double balance;

    Account(String name, String type, double balance) {
        this.accNo = nextAccNo++;
        this.name = name;
        this.type = type;
        this.balance = balance;
    }

    void checkBalance() {
        System.out.println("Balance: Rs " + balance);
    }

    void deposit(double amt) {
        balance += amt;
        System.out.println("Deposited Rs " + amt);
    }

    void withdraw(double amt) {
        System.out.println("Withdraw method of Account");
    }
}

class StandardAccount extends Account {

    StandardAccount(String name, double balance) {
        super(name, "Standard", balance);
    }

    void withdraw(double amt) {
        if (amt <= 100000) {
            balance -= amt;
            System.out.println("Withdrawn Rs " + amt);
        } else if (amt <= 500000) {
            double penalty = amt * 0.005;
            balance -= (amt + penalty);
            System.out.println("Withdrawn Rs " + amt + " with penalty Rs " + penalty);
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
    }
}

class PremiumAccount extends Account {

    PremiumAccount(String name, double balance) {
        super(name, "Premium", balance);
    }

    void withdraw(double amt) {
        if (amt <= 1000000) {
            balance -= amt;
            System.out.println("Withdrawn Rs " + amt);
        } else {
            System.out.println("Withdrawal limit exceeded");
        }
    }
}

public class BankDemo {
    public static void main(String[] args) {

        Account a;

        a = new StandardAccount("Rahul", 800000);
        a.withdraw(200000);
        a.checkBalance();

        a = new PremiumAccount("Anita", 2000000);
        a.withdraw(500000);
        a.checkBalance();
    }
}