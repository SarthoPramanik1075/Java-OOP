import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
interface Flyable{
    int x=19;
    void fly();
}
interface Swimable{
    void swim();
}
class Duck implements Flyable, Swimable{
    public void fly(){
//        Scanner sc=new Scanner(System.in);
//        =sc.nextInt();
        System.out.println(x);
        System.out.println("Duck is flying");
    }
    public void swim(){
        System.out.println("Duck is swimming");
    }
}
public class Main {
    public static void main(String[] args) {
        Duck d=new Duck();
        d.fly();
        d.swim();

    }
}