//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Employee{

    public double salary;

    public Employee(double salary){
        this.salary=salary;
    }
    public void work(){
        System.out.println("Working as Employee");
    }
    public double salary(){
        return salary;
    }
}

class HrManager extends Employee{

    public HrManager(double salary){
       super(salary);
    }
    public void work(){
        System.out.println("Manage Employee");
    }
    public void addEmployee(){
        System.out.println("Add Employee");

    }
}
public class Main {
    public static void main(String[] args) {

        Employee E = new Employee(800);
        HrManager H = new HrManager(900);
        E.work();
        System.out.println("S:" + E.salary());
        H.work();
        System.out.println("H: " + H.salary);
    }
}