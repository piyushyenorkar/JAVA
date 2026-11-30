package CoreConcept.ExceptionHandling;

public class PositiveNumberValiator {
    public static void main(String[] args) {
        // PositiveNumber obj = new PositiveNumber();
        // try{
        //     obj.number(18);
        // } catch (PositiveValidatorException e){
        //     System.out.println(e.getMessage());
        // }
        try{
            check(7);
        }catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }    
    static void check(int num){
        if (num <= 0){ 
            throw new IllegalArgumentException("Number must be positive");
        } 
        System.out.println("Ooo Positive Number: " + num);
    } 
}
// class PositiveValidatorException extends Exception{
//     PositiveValidatorException(String message){
//     super(message);
//     }
// }
// class PositiveNumber {
//     void number(int num) throws PositiveValidatorException {
//         if (num < 0){
//             throw new PositiveValidatorException("Negative Number");
//         }
//         System.out.println("Positive Number");
//     }
// }
