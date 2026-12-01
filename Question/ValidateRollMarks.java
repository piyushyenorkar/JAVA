package Question;

import java.util.Scanner;

public class ValidateRollMarks {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
          int roll = readrollno("Enter Your RollNo: ");
          int mark = readMarks("Enter Your Marks: ");

          System.out.println("Roll No: " + roll);
          System.out.println("Marks: " + mark);

          sc.close();
    }
    private static int readrollno(String message){
        while(true){
            System.out.println(message);
            String input = sc.nextLine();
            try{
                int value = Integer.parseInt(input);
                if (value > 0){
                    return value;
                }
                System.out.println("Roll number must be greater than 0.");
            }catch(NumberFormatException e){
                System.out.println("Invalid input! Enter a Roll number.");
            }
        }
    }
    private static int readMarks(String message){
        while(true){
            System.out.println(message);
            String input = sc.nextLine();
            try{
                int value = Integer.parseInt(input);
                if (value > 0 && value < 100){
                    return value;
                }
                System.out.println("Marks should be in 0 to 100");
            }catch(NumberFormatException e){
                System.out.println("Invalid input");
            }
        }
    }
}
