package CoreConcept.ExceptionHandling;

public class CatchBlocksOrder {
    public static void main(String[] args) {
    try{
        int[] value = {10, 20};
        System.out.println(value[1]);
        int result = 10/0;
        System.out.println(result);
    } catch(ArrayIndexOutOfBoundsException e){
        System.out.println("invalid array position");
    } catch(ArithmeticException e){
        System.out.println("cannot divide by zero"); 
    } catch(Exception e){ //Global Exception (used if i dont know which exceotion to use)
        System.out.println("Some other problem occured");
    }
}
}
