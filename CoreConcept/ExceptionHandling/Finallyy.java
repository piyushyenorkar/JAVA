package CoreConcept.ExceptionHandling;

public class Finallyy {
    public static void main(String[] args){
        try{
        System.out.println("opening operation");
        int answer = 10/0;
        System.out.println(answer);
        } catch(ArithmeticException e) {
            System.out.println("calculation failed");
        } finally{
            System.out.println("cleanup stop");
        }
    }
}
