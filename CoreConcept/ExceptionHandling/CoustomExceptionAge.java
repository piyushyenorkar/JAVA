package CoreConcept.ExceptionHandling;

public class CoustomExceptionAge {
    public static void main(String[] args) {
        try{
            AgeValidator.verify(16);
        } catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
    }
}
class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}
class AgeValidator{
    static void verify(int age) throws InvalidAgeException{
        if (age < 18){
            throw new InvalidAgeException("Minimum Age is 18");
        }
         System.out.println("Eligible:");
    }


}