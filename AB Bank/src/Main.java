import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
interface Transaction{
    void deposit();
    void withdraw();
}

abstract class Account{

    abstract void savingAccount();
    abstract void currentAccount();
}

class SavingCurrent extends Account{

    public double balance;

    public SavingCurrent(double balance){
        this.balance= balance;
    }
    void savingAccount(){
        double yearlyCharge=((5*balance)/100);

        System.out.println("Charge: "+ yearlyCharge);
    }

    void currentAccount(){
        double yearlyCharge=((10*balance)/100);

        System.out.println("Charge: "+ yearlyCharge);

        }
    }


class DepositWithdraw implements Transaction{

    public void deposit(){
        System.out.println("Money is added in your account");
    }

    public void withdraw(){
        System.out.println("Collect your money");
    }

}



public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double balance=sc.nextDouble();

        Account s=new SavingCurrent(balance);

        DepositWithdraw d=new DepositWithdraw();


        s.savingAccount();
        s.currentAccount();

        d.deposit();
        d.withdraw();

    }
}