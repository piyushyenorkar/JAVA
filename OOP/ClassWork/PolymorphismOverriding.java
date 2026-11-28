package OOP.ClassWork;

public class PolymorphismOverriding {
    public static void main(String[] args) {
        animal a1 = new dog();
        animal a2 = new cat();
        a1.sound();
        a2.sound();
    }
}
class animal {
    void sound(){
        System.out.println("Animal sound");
    }
}
class dog extends animal {
@Override 
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends animal {
@Override
    void sound(){
        System.out.println("cat meows");
    }
}