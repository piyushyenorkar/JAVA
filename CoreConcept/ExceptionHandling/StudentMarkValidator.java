package CoreConcept.ExceptionHandling;

public class StudentMarkValidator {
    public static void main(String[] args) {
        StudentMarks obj = new StudentMarks();
        try{
            obj.Student(90);
        }catch (InvalidMarksException e){
            System.out.println(e.getMessage());
        }
    }
}

class InvalidMarksException extends Exception{
    InvalidMarksException(String message){
    super(message);
    }
}
class StudentMarks{
    void Student(int marks) throws InvalidMarksException {
        if (marks <= 0 || marks >= 100){
            throw new InvalidMarksException("Marks should range in 0 to 100");
        }
        System.out.println("Marks are in range");
    }
}