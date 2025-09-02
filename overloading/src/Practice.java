// Demonstrating Method Overloading

import java.util.Scanner;

class Add {
    public int a;
    public int b;

    public Add(int a, int b)
    {
        this.a=a;
        this.b=b;
    }

    public void sum(int a, int b){
        System.out.println("From method 1:" + (a+b));
    }

    public void sum(int a, int b, int c){
        System.out.println("From method 2:" + (a+b+c));
    }
}

public class Practice{
    public static void main(String[] args){
        //Scanner sc=new Scanner(System.in);

        Add c=new Add(0,0);
        c.sum(2,3);
        c.sum(1,2,4);

    }

}