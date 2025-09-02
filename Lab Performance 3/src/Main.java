import java.awt.*;

abstract class Shape{
    abstract void draw();

    public void message(){
        System.out.println("All are Drawn");
    }

}

class Circle extends Shape{
    void draw() {
        System.out.println("Drawing a circle");
    }
}

class Rectangle extends Shape{
    void draw(){
        System.out.println("Drawing a Rectangle");
    }
}


public class Main {
    public static void main(String[] args) {
        Shape c=new Circle();
        Shape r=new Rectangle();

        c.draw();
        r.draw();
        c.message();

    }

}