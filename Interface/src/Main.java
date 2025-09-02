//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
interface MyInterface{
    public void method1();
    public void method2();
}

class Demo implements MyInterface {
    public void method1(){
        System.out.println("Implement method1");

    }
    public void method2(){
        System.out.println("Implement method2");
    }

}
public class Main {
    public static void main(String[] args) {
        Demo d=new Demo();
        d.method1();
        d.method2();
    }
}
