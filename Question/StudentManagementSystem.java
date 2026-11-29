package Question;

public class StudentManagementSystem {
    //1. Student Management System (Classes, objects, fields and methods)
    //Create a Student class with roll number, name and marks in three subjects. Add methods to set details, calculate total, calculate percentage and display the student's information. Create two Student objects.
    public static void main(String[] args) {

        students obj1 = new students();
        students obj2 = new students();
        obj1.setdetails(1, "Piyush", 20.4, 30.5, 59.9);
        obj2.setdetails(2, "Debss", 89, 70, 90);
        obj1.display();
        obj2.display();
    }
}
class students{
    int rollno;
    String name;
    double m1, m2, m3;
    void setdetails(int rollno, String name, double a, double b, double c){
        this.rollno = rollno;
        this.name = name;
        m1 = a;
        m2 = b;
        m3 = c;
    }
    double total(){
        return m1 + m2 + m3;
    }
    double calculatepercentage(){
        return total()/3;
    }
    void display(){
        System.out.println(rollno + " | " + name + " | Total: " + total() + " | Percentage: " + calculatepercentage());
    }

}