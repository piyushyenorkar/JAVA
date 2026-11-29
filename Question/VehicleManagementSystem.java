package Question;

public class VehicleManagementSystem {
    //4. Vehicle Management System (Inheritance, overriding and super)
    //Create Vehicle with brand and speed. Derive Car with seats and Bike with engineCC. Override displayDetails() in both child classes and display common and specialized details.
    public static void main(String[] args) {
        Vehical obj1;
        Vehical obj2;
        obj1 = new Car(5);
        obj2 = new Bike(220);
        obj1.displayDetails();
        obj2.displayDetails();


    }
}
class Vehical {
    String brand;
    double speed;
    Vehical(String brand, double speed){
        this.brand = brand;
        this.speed = speed;
    }
    void displayDetails(){
        System.out.println(brand + speed);
    }

}
class Car extends Vehical {
    int seats;
    Car(int seats){
        super("Audi", 110);
        this.seats =seats;
    }
    @Override 
    void displayDetails(){
        System.out.println(brand + " | " + speed + " | " + seats);
    }
}
class Bike extends Vehical {
    int enginecc;
    Bike(int enginecc){
        super("Hero", 70);
        this.enginecc = enginecc;
    }
    @Override 
    void displayDetails(){
        System.out.println(brand + " | " + speed + " | " + enginecc);
    }

}
