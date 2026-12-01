package CoreConcept.UserInputKeywords;

public class StaticKeyword {
    public static void main(String[] args) {
        student.showInstitute();
        student a = new student(101);
        student b = new student(102);
        a.rollno = 30;
        //a.Institute = "xyz";
        System.out.println(a.rollno);
        System.out.println(b.rollno);
        //System.out.println(a.Institute);
        //System.out.println(b.Institute);  
        //this belong to current class object & static belong to current class      
    }
}
class student{
    static String Institute = "the tech academy";
    int rollno;
    
    student(int rollno){
        this.rollno = rollno;
    }
    static void showInstitute(){
        System.out.println(Institute);
    }
    
}