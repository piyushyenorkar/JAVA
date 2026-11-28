package OOP.HomeWork;

public class UseOfSuper {
    public static void main(String[] args) {
        parent obj = new child(10, 20, 30);
        obj.display();
    }
}
class parent{
    int a;
    int b;
    parent(int a, int b){
        this.a = a;
        this.b = b;
    }
    void display(){
        System.out.println("a: " + a + " \nb: " + b);
    }
}
class child extends parent{
    int c;
    child(int a, int b, int c){
        super(a, b);
        this.c = c;
    }
    void display(){
        super.display();
        System.out.println("c: " + c);
    }
}
