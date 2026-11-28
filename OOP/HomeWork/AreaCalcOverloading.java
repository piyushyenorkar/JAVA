package OOP.HomeWork;

public class AreaCalcOverloading {
    public static void main(String[] args) {
        areacalc obj = new areacalc();
        obj.display();
    }
}
class areacalc {
    int area(int side){
        return side * side;
    }
    int area(int a, int b){
        return a * b;
    }
    double area(double r){
        return 3.14 * r * r;
    }
    void display(){
        System.out.println("Square: " + area(9));
        System.out.println("Rectangle: " + area(9, 8));
        System.out.println("Circle: " + area(4.56));
    }
}