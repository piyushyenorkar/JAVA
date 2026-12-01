package CoreConcept.Exercise;

public class ParseUserInput {
    public static void main(String[] args) {
        String input = "123";
        try{
            int number = Integer.parseInt(input);
            System.out.println(number);
        } catch (NumberFormatException e){
            System.out.println("Please provide digit only");
        } finally {
            System.out.println("Input processing finished");
        }
    }
}
