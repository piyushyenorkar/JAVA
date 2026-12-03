package Question;

public class StaticInstanceConstructer {
    public static void main(String[] args ){
    demo obj1 = new demo();
    demo obj2 = new demo();
    obj1.display();
    obj2.display();
}}
class demo {
    static{
        System.out.println("Static block running...");
    }
    {
        
        System.out.println("Instance block running...");
    }
    demo(){
        System.out.println("Constructer running...");
    }
    void display(){
        System.out.println("Method running...");
    }
}