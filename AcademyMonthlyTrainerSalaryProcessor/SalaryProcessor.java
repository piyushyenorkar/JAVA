package AcademyMonthlyTrainerSalaryProcessor;

import java.util.Scanner;

public class SalaryProcessor {

    final static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Academy Monthly Trainer Salary Processor ===");
            System.out.println("1. Process Single Trainer");
            System.out.println("2. Process Three Trainers (Extension)");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine().trim();

            if (choice.equals("3")) {
                System.out.println("Exiting...");
                break;
            } else if (choice.equals("1")) {
                processTrainer();
            } else if (choice.equals("2")) {
                double totalPayout = 0.0;
                for (int i = 1; i <= 3; i++) {
                    System.out.println("\n--- Trainer " + i + " of 3 ---");
                    totalPayout += processTrainer();
                }
                System.out.printf("Total Payout for 3 Trainers: %.2f\n", totalPayout);
            } else {
                System.out.println("Invalid input. Please enter 1, 2, or 3.");
            }
        }
    }

    public static double processTrainer() {
        // 1. Validate Trainer Name
        String trainerName;
        while (true) {
            System.out.print("Enter Trainer Name: ");
            trainerName = sc.nextLine().trim();
            if (!trainerName.isEmpty()) {
                break;
            }
            System.out.println("Error: Trainer name cannot be blank.");
        }

        // 2. Validate Base Salary (Must be greater than 0)
        double baseSalary;
        while (true) {
            System.out.print("Enter Base Salary: ");
            String salaryInput = sc.nextLine().trim();
            try {
                baseSalary = Double.parseDouble(salaryInput);
                if (baseSalary > 0) {
                    break;
                }
                System.out.println("Error: Salary must be greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number for salary.");
            }
        }

        // 3. Validate Working Days (Must be 1-31)
        int workingDays;
        while (true) {
            System.out.print("Enter Working Days (1-31): ");
            String workingInput = sc.nextLine().trim();
            try {
                workingDays = Integer.parseInt(workingInput);
                if (workingDays >= 1 && workingDays <= 31) {
                    break;
                }
                System.out.println("Error: Working days must be between 1 and 31.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid integer.");
            }
        }

        // 4. Validate Present Days & Paid Leave (Non-negative, sum <= working days)
        int presentDays;
        int paidLeaveDays;
        while (true) {
            // Get Present Days
            while (true) {
                System.out.print("Enter Days Present: ");
                String presentInput = sc.nextLine().trim();
                try {
                    presentDays = Integer.parseInt(presentInput);
                    if (presentDays >= 0) {
                        break;
                    }
                    System.out.println("Error: Present days cannot be negative.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid integer.");
                }
            }

            // Get Approved Paid-Leave Days
            while (true) {
                System.out.print("Enter Approved Paid-Leave Days: ");
                String leaveInput = sc.nextLine().trim();
                try {
                    paidLeaveDays = Integer.parseInt(leaveInput);
                    if (paidLeaveDays >= 0) {
                        break;
                    }
                    System.out.println("Error: Paid leave days cannot be negative.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: Please enter a valid integer.");
                }
            }

            // Check combined constraint
            if (presentDays + paidLeaveDays <= workingDays) {
                break;
            } else {
                System.out.println("Error: Sum of present days (" + presentDays + ") and paid leave ("
                        + paidLeaveDays + ") cannot exceed working days (" + workingDays + "). Please re-enter.");
            }
        }

        // 5. Calculations
        int payableDays = presentDays + paidLeaveDays;
        double dailyRate = baseSalary / workingDays;
        double attendancePercentage = ((double) payableDays / workingDays) * 100.0;
        double grossPayable = dailyRate * payableDays;

        // Penalty check: If payable days < 75% of working days, deduct 2% of base salary
        double penalty = 0.0;
        if (payableDays < (0.75 * workingDays)) {
            penalty = baseSalary * 0.02;
        }

        double finalPayable = grossPayable - penalty;
        if (finalPayable < 0) {
            finalPayable = 0.0; // Final payable cannot be negative
        }

        // 6. Output Salary Slip
        System.out.println("\n Trainer Salary Summary ");
        System.out.println("Trainer Name: " + trainerName);
        System.out.printf("Daily Rate: %.2f\n", dailyRate);
        System.out.println("Payable Days: " + payableDays);
        System.out.printf("Attendance Percentage: %.2f%%\n", attendancePercentage);
        System.out.printf("Gross Payable: %.2f\n", grossPayable);
        System.out.printf("Penalty: %.2f\n", penalty);
        System.out.printf("Final Payable: %.2f\n", finalPayable);

        return finalPayable;
    }
}

