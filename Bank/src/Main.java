import java.util.Scanner;

interface AbBank {
    void deposit(double amount);
    void withdraw(double amount);
    double getBalance();
}


abstract class Account implements AbBank {
    protected double balance;

    public Account(double Balance) {
        this.balance = Balance;
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
    }

    @Override
    public double getBalance() {
        return balance;
    }

    @Override
    public abstract void withdraw(double amount);
}

class SavingAccount extends Account {
    public SavingAccount(double Balance) {
        super(Balance);
    }

    @Override
    public void withdraw(double amount) {
        double minimumBalance = (balance * 5)/100;
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Collect your money: " + amount);
        } else {
            System.out.println("Sorry. Must keep at least " +minimumBalance+ "balance.");
        }
    }
}

// CurrentAccount must leave at least 2%
class CurrentAccount extends Account {
    public CurrentAccount(double Balance) {
        super(Balance);
    }

    @Override
    public void withdraw(double amount) {
        double minimumBalance = (balance * 2)/100;
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawn : " + amount +"Taka");
        } else {
            System.out.println("Sorry. Must keep at least " +minimumBalance+ "balance.");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double balance=sc.nextDouble();

        Account saving = new SavingAccount(balance);
        Account current = new CurrentAccount(balance);


        saving.deposit(200);
        saving.withdraw(1100);

        System.out.println("Saving Balance: " + saving.getBalance());

        current.deposit(500);
        current.withdraw(1400);

        System.out.println("Current Balance: " + current.getBalance());
    }
}