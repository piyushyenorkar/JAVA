package Question;

public class HospitalManagementSystem {
    public static void main(String[] args) {
    //10. Hospital Management System (Inheritance, constructor chaining and overriding)
    //Create Person with name and age. Derive Doctor with specialization and consultation fee, and Patient with disease and assigned doctor. Initialize using constructors, override display() and show complete details.
    Person obj = new Doctor("Piyush", 23, "NeuroSurgeon", 1500);
    obj.display();
    Person obj1 = new Patient("Piyush", 23, "Dengu", "Piyush");
    obj1.display();

    }
}
class Person {
    String name;
    int age;

    Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    void display(){

    }
}
class Doctor extends Person{
    String specialization;
    int consultationFee;

    Doctor(String name, int age, String specialization, int consultationFee){
        super(name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    @Override 
    void display(){
        System.out.println(name + " | " + age + " | " + specialization + " | " + consultationFee);
    }
}
class Patient extends Person{
    String disease;
    String assignedDoc;

    Patient(String name, int age, String disease, String assignedDoc){
        super(name, age);
        this.disease = disease;
        this.assignedDoc = assignedDoc;
    }

    @Override 
    void display(){
        System.out.println(name + " | " + age + " | " + disease + " | " + assignedDoc);
    }
}