package com.techforge.jdbc;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CarChallanDetailsDAO dao = new CarChallanDetailsDAO();
        Scanner sc = new Scanner(System.in);

        // 1. Show existing records first
        System.out.println("--- Current Car Challan Records ---");
        dao.displayAll();

        // 2. Ask the user to enter details for a new record
        System.out.println("\n--- Enter New Car Challan Details ---");

        System.out.print("Enter Vehicle ID (number): ");
        int vehicalId = sc.nextInt();
        sc.nextLine(); // Clears the leftover Enter key from buffer

        System.out.print("Enter Brand: ");
        String brand = sc.nextLine();

        System.out.print("Enter Chassis Number (number): ");
        int chais = sc.nextInt();

        System.out.print("Enter Total Number of Challans: ");
        int totalChallan = sc.nextInt();
        sc.nextLine(); // Clears the leftover Enter key from buffer

        System.out.print("Enter Challan Category: ");
        String category = sc.nextLine();

        System.out.print("Enter Challan Category Amount: ");
        double categoryAmount = sc.nextDouble();

        System.out.print("Enter Total Amount: ");
        double totalAmount = sc.nextDouble();
        sc.nextLine(); // Clears the leftover Enter key from buffer

        System.out.print("Enter Vehicle Owner Name: ");
        String ownerName = sc.nextLine();

        System.out.print("Enter Owner Mobile Number: ");
        String ownerMobile = sc.nextLine();

        // 3. Insert the entered values into the database
        dao.add(vehicalId, brand, chais, totalChallan, category, categoryAmount, totalAmount, ownerName, ownerMobile);

        // 4. Display the updated table
        System.out.println("\n--- Updated Car Challan Records ---");
        dao.displayAll();

        sc.close();
    }
}
