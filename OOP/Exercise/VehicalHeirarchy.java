package OOP.Exercise;

public class VehicalHeirarchy {
    public static void main(String[] args) {
        vehical obj;
        obj = new car("hero", 80);
        obj.display();
        obj = new bike();
        obj.display();
        // bike obj = new bike();
        // obj.display();
        // car obj1 = new car("hero", 80);
        // obj1.display();
    }
}
class vehical {
    String brand;
    int speed;

    vehical(String brand, int speed){
        this.brand = brand;
        this.speed = speed;
    }
    void display(){
        System.out.println("Brand: " + brand + "\nspeed: " + speed);
    }
}
class car extends vehical{
    car(String brand, int speed){
        super(brand, speed);
    }
    void display(){
        System.out.println("Brand car: " + brand + "\nspeed car: " + speed);
    }
}

class bike extends vehical{
    bike(){
        super("Honda", 80);
    }
    void display(){
        System.out.println("Brand bike: " + brand + "\nspeed bike: " + speed);
    }
}