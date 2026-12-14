package com.techforge.jdbc;

import java.sql.*; 

public class CarChallanDetailsDAO {

    private void error(SQLException e) {
        System.err.println("Database Error: " + e.getMessage());
        e.printStackTrace();
    }

    public void displayAll() {
        String sql = "SELECT Vehical_id, Brand, Chais, Total_no_of_challan, Challan_Category, " +
                     "Challan_Category_Amount, Total_Amount, Vehical_Owner_Name, Vehical_Owner_Mobile_Number " +
                     "FROM Car_Challan_Details ORDER BY Vehical_id";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            // Print table header
            System.out.printf("%-6s %-14s %-10s %-10s %-18s %-14s %-14s %-22s %-15s%n",
                    "ID", "BRAND", "CHASSIS", "CHALLANS", "CATEGORY", "CAT_AMT", "TOTAL_AMT", "OWNER_NAME", "MOBILE");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------------");

            // Print each row from the database
            while (rs.next()) {
                System.out.printf("%-6d %-14s %-10d %-10d %-18s %-14.2f %-14.2f %-22s %-15s%n",
                        rs.getInt("Vehical_id"),
                        rs.getString("Brand"),
                        rs.getInt("Chais"),
                        rs.getInt("Total_no_of_challan"),
                        rs.getString("Challan_Category"),
                        rs.getDouble("Challan_Category_Amount"),
                        rs.getDouble("Total_Amount"),
                        rs.getString("Vehical_Owner_Name"),
                        rs.getString("Vehical_Owner_Mobile_Number")
                );
            }

        } catch (SQLException e) {
            error(e);
        }
    }

    
    public void add(int vehicalId, String brand, int chais, int totalChallan, String category, double categoryAmount, double totalAmount, String ownerName, String ownerMobile) {
        String sql = "INSERT INTO Car_Challan_Details (Vehical_id, Brand, Chais, Total_no_of_challan, Challan_Category, " +
                     "Challan_Category_Amount, Total_Amount, Vehical_Owner_Name, Vehical_Owner_Mobile_Number) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, vehicalId);
            ps.setString(2, brand); 
            ps.setInt(3, chais);
            ps.setInt(4, totalChallan);
            ps.setString(5, category);
            ps.setDouble(6, categoryAmount);
            ps.setDouble(7, totalAmount);
            ps.setString(8, ownerName);
            ps.setString(9, ownerMobile);
            System.out.println(ps.executeUpdate()+" student row(s) inserted.");
        } catch (SQLException e) {
            error(e);
        }
    }
}
