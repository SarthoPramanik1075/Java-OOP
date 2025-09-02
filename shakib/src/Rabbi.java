import java.util.List;
import java.util.ArrayList;

abstract class Employe {
    private String name;
    private int employeeId;

    public Employe(String name , int employeeId){
        this.name=name;
        this.employeeId=employeeId;
    }

    public abstract double calculateSalary();

    public String getName() {
        return name;
    }
}

class SalariedEmployee extends Employe {

    double annualSalary;

    public SalariedEmployee(String name,int employeeId,double annualSalary){
        super(name, employeeId);
        this.annualSalary=annualSalary;
    }
    @Override
    public double calculateSalary(){
        return annualSalary /12;
    }

}

class HourlyEmployee extends Employe {

    private double hourlyRate;
    private int hoursWorked;

    public HourlyEmployee(String name,int employeeId,double hourlyRate,int hoursWorked){
        super(name, employeeId);
        this.hourlyRate=hourlyRate;
        this.hoursWorked=hoursWorked;
    }

    @Override
    public double calculateSalary(){
        return hourlyRate * hoursWorked;
    }
}

class CommissionEmployee extends Employe {
    private double baseSalary;
    private double salesMade;
    private double commissionRate;

    public CommissionEmployee(String name, int employeeId, double baseSalary, double salesMade, double commissionRate) {
        super(name, employeeId);
        this.baseSalary = baseSalary;
        this.salesMade = salesMade;
        this.commissionRate = commissionRate;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + (salesMade * commissionRate);
    }

}



public class Rabbi {
    public static void main(String args[]){

        List<Employe> employees= new ArrayList<>();

        employees.add(new SalariedEmployee("Alice Smith", 101, 60000.0));
        employees.add(new HourlyEmployee("Bob Johnson", 102, 20.0, 160));
        employees.add(new CommissionEmployee("Charlie Brown", 103, 5000.0, 20000.0, 0.1));

        for (Employe emp : employees) {
            System.out.println(emp.getName() + "'s salary: $" + String.format("%.2f", emp.calculateSalary()));
        }

    }
}