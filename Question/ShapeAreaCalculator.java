package Question;

public class ShapeAreaCalculator {
    //5. Shape Area Calculator (Runtime polymorphism and overriding)
    //Create Shape with calculateArea(). Derive Circle, Rectangle and Triangle. Override calculateArea() in each child class. Use a Shape reference to invoke each implementation.
    public static void main(String[] args) {
        Shape obj;
        obj = new Circle(9.8);
        System.out.println("Circle: " + obj.calculateArea());

        obj = new Rectangle(20, 30);
        System.out.println("Rectangle: " + obj.calculateArea());

        obj = new Triangle(70, 30);
        System.out.println("Circle: " + obj.calculateArea());
    }
}
class Shape{
    int side;
    int length;
    int breadth;
    double radius;
    double calculateArea(){
        return 0;
    }
}
class Circle extends Shape {
    double radius;
    Circle(double radius){
        this.radius = radius;
    }
    @Override 
    double calculateArea(){
        return 3.14 * radius * radius;
    }
}
class Rectangle extends Shape {
    int length;
    int breadth;
    Rectangle(int length, int breadth){
        this.length = length;
        this.breadth = breadth;
    }
    @Override 
    double calculateArea(){
        return length * breadth;
    }
}
class Triangle extends Shape {
    double base;
    double height;
    Triangle(double base, double height){
        this.base = base;
        this.height = height;
    }
    @Override 
    double calculateArea(){
        return 0.5 * base * height;
    }
}
