package Question;
import java.util.Scanner;
public class StringtoINT {
    public static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
        int agee = getAge("Enter your age:");
        System.out.println("int     : " + agee);
        sc.close();



    }
    private static int getAge(String message){
    while(true){
        System.out.println(message);
        String age = sc.nextLine().trim();
    try{
     return Integer.parseInt(age);
    } catch(NumberFormatException e){
        System.out.println("Invalid input: " + age);
    }
    }
}
}

