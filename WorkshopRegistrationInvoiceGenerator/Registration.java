package WorkshopRegistrationInvoiceGenerator;

import java.util.Scanner;
public class Registration {
    final static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        while(true){
            System.out.println("\n=== Workshop Registration System ===");
            System.out.println("1. New Registration");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            
            String input = sc.nextLine();
            if(input.equals("2")){
                System.out.println("Exiting...");
                break;
            } else if(!input.equals("1")){
                System.out.println("invalid input. Please enter 1 or 2.");
                continue;}
        

        String name;
        while(true){
            System.out.println("Enter Name");
            name = sc.nextLine().trim();
            if (!name.isEmpty()){
                break;
            }
            System.out.println("Error: Name cannot be blank");
        }

        int category;
        while(true){
            System.out.println("Enter Category: 1. Student or 2. Proffesional");
            String catInput = sc.nextLine().trim();
            try{
                category = Integer.parseInt(catInput);
                if(category == 1 || category == 2){
                    break;
                }System.out.println("Enter a valid category 1 or 2");
            }catch(NumberFormatException e){
                System.out.println("Error: Please enter a valid number (1 or 2).");
            }
        }

        int seatCount;
        while(true){
            System.out.println("Enter Seat Count");
            String seatInput = sc.nextLine().trim();
            try{
                seatCount = Integer.parseInt(seatInput);
                if(seatCount>=1 && seatCount<=20){
                    break;
                }System.out.println("Enter a valid seat count greater than 0");
            }catch(NumberFormatException e){
                System.out.println("Error: Please enter a valid number.");
            }
        }
        boolean earlyBirdDiscount;
        while(true){
            System.out.println("Early Bird Discount? (Y/N)");
            String discountInput = sc.nextLine().trim().toUpperCase();
            if(discountInput.equals("Y")){
                earlyBirdDiscount = true;
                break;
            } else if(discountInput.equals("N")){
                earlyBirdDiscount = false;
                break;
            } else {
                System.out.println("Error: Please enter 'Y' or 'N'.");
            }
        }

        double ratePerSeat;
        String categoryName;
        if(category == 1){
            ratePerSeat = 1200.0;
            categoryName = "Student";
        } else {
            ratePerSeat = 2000.0;
            categoryName = "Professional";
        }

        double subtotal = ratePerSeat * seatCount;

        double earlyBirdDiscountAmount = 0.0;
        if(earlyBirdDiscount == true){
            earlyBirdDiscountAmount = subtotal * 0.1; 
        }else{
            earlyBirdDiscountAmount = 0.0;
        }
        double afterEarlyBirdDiscount = subtotal - earlyBirdDiscountAmount;

        double groupDiscountAmount = 0.0;
        if(seatCount >= 5){
            groupDiscountAmount = afterEarlyBirdDiscount * 0.05; 
        }else{
            groupDiscountAmount = 0.0;
        }

        double taxableAmount = afterEarlyBirdDiscount - groupDiscountAmount;

        double GSTtaxAmount = taxableAmount * 0.18;

        double finalPayableAmount = taxableAmount + GSTtaxAmount;

        System.out.println("\n=== Invoice ===");
        System.out.println("Name: " + name);    
        System.out.println("Category: " + categoryName);
        System.out.println("Seat Count: " + seatCount);
        System.out.printf("Rate per Seat: %.2f\n", ratePerSeat);
        System.out.printf("Subtotal: %.2f\n", subtotal);
        System.out.printf("Early Bird Discount: %.2f\n", earlyBirdDiscountAmount);
        System.out.printf("After Early Bird Discount: %.2f\n", afterEarlyBirdDiscount);
        System.out.printf("Group Discount: %.2f\n", groupDiscountAmount);
        System.out.printf("Taxable Amount: %.2f\n", taxableAmount);
        System.out.printf("GST Tax Amount: %.2f\n", GSTtaxAmount);
        System.out.printf("Final Payable Amount: %.2f\n", finalPayableAmount);
    }

}}