//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

class test {
    public int x;

    public void run(){
        System.out.println("This is base class");
    }

    public void run(int x){
        int sum=5+x;
        System.out.println(sum);
    }
}

class test_2 extends test{
    public int y;
    public void run(){
        System.out.println("This is child class");
        super.run();
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int x=sc.nextInt();

        test t=new test();
        t.run();
        t.run(x);

        test_2 t2=new test_2();
        t2.run();

    }
}