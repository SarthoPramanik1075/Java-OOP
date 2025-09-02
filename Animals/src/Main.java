import org.w3c.dom.ls.LSOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class animal{
    public void makeSound(){
        System.out.println("Roar");
    }
}
class cat extends animal{
    public void makeSound(){
        System.out.println("Meow");
        super.makeSound();
    }
}
public class Main {
    public static void main(String[] args) {
        cat a=new cat();
        a.makeSound();
    }
}