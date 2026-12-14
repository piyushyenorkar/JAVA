package jdbcpractice;

import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("Vehical Management System");
            System.out.println("1. Add Vehical 2. update Vehical 3. Delete Vehical 4. Display Vehical 5. Exit");
            int choice = readInt(sc, "Enter your choice:");

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                continue;
            }
            switch (choice) {
                case 1: {
                    int Vehicle_id = readInt(sc, "Enter Vehical id");
                    String Brand = readTextOnly(sc, "Enter Vehical Brand");
                    int Chais_number = readInt(sc, "Enter Vehical Chais number");
                    int Total_challans = readInt(sc, "Enter Vehical Total challans");
                    String Challan_category = readTextOnly(sc, "Enter Vehical Challan category");
                    int Challan_category_amount = readInt(sc, "Enter Vehical Challan category amount");
                    int Total_amount = readInt(sc, "Enter Vehical Total amount");
                    String Vehicle_owner_name = readTextOnly(sc, "Enter Vehical owner name");
                    long Vehicle_owner_mobile_no = readLong(sc, "Enter Vehical owner mobile no");

                    Vehicle vehicle = new Vehicle(Vehicle_id, Brand, Chais_number, Total_challans, Challan_category, Challan_category_amount, Total_amount, Vehicle_owner_name, Vehicle_owner_mobile_no);
                    VehicleDAO vehicleDAO = new VehicleDAO();
                    vehicleDAO.insertTable(vehicle);
                    break;
                }
                case 2:{
                    int Vehicle_id = readInt(sc, "Enter Vehical id where you want to update details");
                    String Brand = readTextOnly(sc, "Enter Vehical Brand");
                    int Chais_number = readInt(sc, "Enter Vehical Chais number");
                    int Total_challans = readInt(sc, "Enter Vehical Total challans");
                    String Challan_category = readTextOnly(sc, "Enter Vehical Challan category");
                    int Challan_category_amount = readInt(sc, "Enter Vehical Challan category amount");
                    int Total_amount = readInt(sc, "Enter Vehical Total amount");
                    String Vehicle_owner_name = readTextOnly(sc, "Enter Vehical owner name");
                    long Vehicle_owner_mobile_no = readLong(sc, "Enter Vehical owner mobile no");

                    Vehicle UpdateVehicle = new Vehicle(Vehicle_id, Brand, Chais_number, Total_challans, Challan_category, Challan_category_amount, Total_amount, Vehicle_owner_name, Vehicle_owner_mobile_no);
                    VehicleDAO UpdateVehicleDAO = new VehicleDAO();
                    UpdateVehicleDAO.updateTable(UpdateVehicle);
                }
                case 3:
                case 4:
                    System.out.println("This option is not implemented yet.");
                    break;
                case 5:
                    System.out.println("Exit");
                    return;
            }
        }
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer number only.");
            }
        }
    }

    private static long readLong(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            try {
                return Long.parseLong(input);
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter valid digits only.");
            }
        }
    }

    private static String readTextOnly(Scanner sc, String prompt) {
        while (true) {
            System.out.println(prompt);
            String input = sc.nextLine().trim();
            if (!input.isEmpty() && input.matches("[a-zA-Z ]+")) {
                return input;
            }
            System.out.println("Error: Please enter letters only (no numbers or symbols).");
        }
    }
}
