package Question;

public class StaticValueUsage {
    //Create a static collegeName and an instance studentName; create three objects and demonstrate shared vs individual values.
    public static void main(String[] args) {
        student obj1 = new student("Piyush");
        student obj2 = new student("Debass");
        student obj3 = new student("Sassin");
        
        obj1.display();
        obj2.display();
        obj3.display();

        student.college = "Xyz college";
        obj1.display();
        obj2.display();
        obj3.display();

        obj2.StudentName = "Dobuu";
        obj1.display();
        obj2.display();
        obj3.display();

    }
}
class student{
    static String college = "Abc College";
    String StudentName;

    student(String StudentName){
        this.StudentName = StudentName;
    }

    void display(){
        System.out.println(StudentName + " Studied in " + college + "\n");
    }
}