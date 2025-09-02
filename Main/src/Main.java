
interface Serviceable {
    void reportStatus();
}

class Vehicle {
    protected String model;
    protected String mileage;

    Vehicle(String model, String mileage) {
        this.model = model;
        this.mileage = mileage;
    }

    public void reportStatus() {
        System.out.println("Model: " + model + ", Mileage: " + mileage);
    }
}


class Car extends Vehicle implements Serviceable {
    private String lastServiceDate;

    Car(String model, String mileage, String lastServiceDate) {
        super(model, mileage);
        this.lastServiceDate = lastServiceDate;
    }

    @Override
    public void reportStatus() {
        super.reportStatus();
        System.out.println("Last Service Date: " + lastServiceDate);
    }
}


class Motorcycle extends Vehicle implements Serviceable {
    private String tireCondition;

    Motorcycle(String model, String mileage, String lastServiceMileage) {
        super(model, mileage);
        this.tireCondition = lastServiceMileage;
    }

    @Override
    public void reportStatus() {
        super.reportStatus();
        System.out.println("The Condition of Tire " + tireCondition);
    }
}


public class Main {
    public static void main(String[] args) {
        Serviceable c = new Car("Corolla Camry", "1000 km", "2025-06-01");
        Serviceable b = new Motorcycle("BMW", "2000km", "Tire ok");

        System.out.println("Car Details");
        c.reportStatus();

        System.out.println("Motorcycle Details");
        b.reportStatus();
    }
}