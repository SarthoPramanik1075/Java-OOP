import java.util.Scanner;


class Employee {

    int hoursWorked;

    Employee(int hoursWorked) {

        this.hoursWorked = hoursWorked;
    }

    public int calc() {
        return 0;
    }
}


class Manager extends Employee {
    Manager( int hoursWorked) {
        super(hoursWorked);
    }

    @Override
    public int calc() {
        return hoursWorked * 100;
    }
}


class Worker extends Employee {
    Worker( int hoursWorked) {
        super(hoursWorked);
    }

    @Override
    public int calc() {
        return hoursWorked * 50;
    }
}


public class shkb {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter type of Employee : ");
        String type = input.nextLine();

        System.out.print("Enter total hours worked: ");
        int hours = input.nextInt();

        Employee emp;

        if (type.equalsIgnoreCase("Manager")) {
            emp = new Manager(hours);
        } else if (type.equalsIgnoreCase("Worker")) {
            emp = new Worker(hours);
        } else {
            System.out.println("Invalid employee type.");

            return;
        }

        int salary = emp.calc();
        System.out.println("Salary = " + salary);


    }
}