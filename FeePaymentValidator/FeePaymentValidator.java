package FeePaymentValidator;

import java.util.Scanner;
// Scenario: A fee desk accepts payments and must handle incorrect input safely.• Ask for student ID, student name, course fee and amount paid.
// • Reject non-numeric input, negative values, zero payments and payments greater than the outstanding fee.
// Page 3
// Java Web Development Bootcamp — Day 2
// 飞
// 160%、
// ENG
// 口
// 胆
// • Create a custom exception named InvalidPaymentException for business-rule violations.
// • Calculate remaining balance and payment status: Paid, Partially Paid or Pending • Use separate methods for input validation, payment calculation and receipt display • Ensure the program does not crash when a user enters invalid data
// Stretch: Allow multiple installments and show the total paid so far.
public class FeePaymentValidator {
    static final Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        while(true){
            System.out.println("\n=== Fee Payment Validator ===");
            System.out.println("1. Validate Fee Payment");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");
            
            String input = sc.nextLine();
            if(input.equals("2")){
                System.out.println("Exiting...");
                break;
            } else if(!input.equals("1")){
                System.out.println("invalid input. Please enter 1 or 2.");
                continue;
            }

            validation();
            }
    }
        public static void validation(){

        String studentID;
        while(true){
            System.out.println("Enter Student ID");
            studentID = sc.nextLine().trim();
            try{
                int id = Integer.parseInt(studentID);
                if(id <= 0){
                    throw new NumberFormatException("Student ID must be a positive integer.");
                }
                break;
            } catch(NumberFormatException e){
                throw new NumberFormatException("Invalid Student ID. Please enter a valid integer.");
            }
        }
        
        String studentName;
        while(true){
            System.out.println("Enter Student Name");
            studentName = sc.nextLine().trim();
            if (!studentName.isEmpty()){
                break;
            }
            System.out.println("Error: Student Name cannot be blank");
        }

        String courseFee;
        while(true){
            System.out.println("Enter Course Fee");
            courseFee = sc.nextLine().trim();
            try{
                double fee = Double.parseDouble(courseFee);
                if(fee <= 0){
                    throw new InvalidPaymentException("Course Fee must be a positive number.");
                }
                break;
            } catch(NumberFormatException e){
                System.out.println("Invalid Course Fee. Please enter a valid number.");
            } catch(InvalidPaymentException e){
                System.out.println(e.getMessage());
            }
        }

        String amountPaid;
        while(true){
            System.out.println("Enter Amount Paid");
            amountPaid = sc.nextLine().trim();
            try{
                double paid = Double.parseDouble(amountPaid);
                double fee = Double.parseDouble(courseFee);
                if(paid <= 0){
                    throw new InvalidPaymentException("Amount Paid must be a positive number.");
                }
                if(paid > fee){
                    throw new InvalidPaymentException("Amount Paid cannot exceed Course Fee.");
                }
                break;
            } catch(NumberFormatException e){
                System.out.println("Invalid Amount Paid. Please enter a valid number.");
            } catch(InvalidPaymentException e){
             
               System.out.println(e.getMessage());
            }
        }
                paymentCalculation(studentID, studentName, courseFee, amountPaid);

    }

        // Calculate remaining balance and payment status
        public static void paymentCalculation(String studentID,
            String studentName, String courseFee, String amountPaid){
        double remainingBalance = Double.parseDouble(courseFee) - Double.parseDouble(amountPaid);
        String paymentStatus;
        if (remainingBalance == 0) {
            paymentStatus = "Paid";
        } else if (remainingBalance < Double.parseDouble(courseFee)) {
            paymentStatus = "Partially Paid";
        } else {
            paymentStatus = "Pending";
        }

        displayReceipt(studentID, studentName, courseFee,
                       amountPaid, remainingBalance, paymentStatus);
    }
        public static void displayReceipt(String studentID,
            String studentName, String courseFee, String amountPaid,
            double remainingBalance, String paymentStatus){

        System.out.println("\n===== Payment Summary =====");
        System.out.println("Student ID: " + studentID);
        System.out.println("Student Name: " + studentName);
        System.out.println("Course Fee: Rs. " + courseFee);
        System.out.println("Amount Paid: Rs. " + amountPaid);
        System.out.println("Remaining Balance: Rs. " + remainingBalance);
        System.out.println("Payment Status: " + paymentStatus);
        System.out.println("===========================");
    }
}

class InvalidPaymentException extends RuntimeException {
            public InvalidPaymentException(String message) {
                super(message);
            }
        }
