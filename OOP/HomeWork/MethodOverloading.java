package OOP.HomeWork;

public class MethodOverloading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        calc.display();
    }
}
class Calculator{
    int add(int a, int b){
        return a + b;
    }
    int add(int a, int b, int c){
        return a + b + c;
    }
    double add(double a, double b){
        return a + b;
    }
    void display(){
        System.out.println("Addition of two integers: " + add(10, 20));
        System.out.println("Addition of three integers: " + add(10, 20, 30));
        System.out.println("Addition of two doubles: " + add(10.5, 20.5));    
    }
}