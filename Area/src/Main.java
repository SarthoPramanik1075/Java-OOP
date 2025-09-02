import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Shape{
    public double length, width;
    public double getArea(){
        return 0.0;
    }
}
class Rec extends Shape{
    public Rec(double length, double width){
        this.length=length;
        this.width=width;
    }
    public double getArea(){
        return length*width;

    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        double l=sc.nextDouble();
        double w=sc.nextDouble();

        Rec r=new Rec(l,w);

        double area=r.getArea();
        System.out.println("Area= " + area);
    }
}