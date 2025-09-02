class Animal{
    public void move(){
        System.out.println("Animal moving");
    }
    public void roar(){
        System.out.println("ROAR");
    }
}
class Dog extends Animal{
    public void move(){
        System.out.println("Dog is moving");
    }
}
public class OverRiding {
    public static void main(String[] args) {

        Animal a = new Animal();
        Animal d=new Dog();
        a.move();
        d.move();

    }
}
