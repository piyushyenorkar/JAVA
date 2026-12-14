package jdbcpractice;

import java.sql.*;
public class VehicleDAO{
    public void insertTable(Vehicle Vehicle){
        try {
            Connection con = DB.getConnection();
            String query = Query.Insert;
            PreparedStatement stmt = con.prepareStatement(query);
            stmt.setInt(1, Vehicle.getVehicle_id());
            stmt.setString(2, Vehicle.getBrand());
            stmt.setInt(3, Vehicle.getChais_number());
            stmt.setInt(4, Vehicle.getTotal_challans());
            stmt.setString(5, Vehicle.getChallan_category());
            stmt.setInt(6, Vehicle.getChallan_category_amount());
            stmt.setInt(7, Vehicle.getTotal_amount());
            stmt.setString(8, Vehicle.getVehicle_owner_name());
            stmt.setLong(9, Vehicle.getVehicle_owner_mobile_no());

            stmt.executeUpdate();
            stmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void updateTable(Vehicle Vehicle){
        try{
        Connection conn = DB.getConnection();
        String query = Query.Update;
        PreparedStatement stmt = conn.prepareStatement(query);
        stmt.setInt(1, Vehicle.getVehicle_id());
        stmt.setString(2, Vehicle.getBrand());
        stmt.setInt(3, Vehicle.getChais_number());
        stmt.setInt(4, Vehicle.getTotal_challans());
        stmt.setString(5, Vehicle.getChallan_category());
        stmt.setInt(6, Vehicle.getChallan_category_amount());
        stmt.setInt(7, Vehicle.getTotal_amount());
        stmt.setString(8, Vehicle.getVehicle_owner_name());
        stmt.setLong(9, Vehicle.getVehicle_owner_mobile_no());

        int rowsAffected = stmt.executeUpdate();
        if (rowsAffected > 0) {
            System.out.println("Vehicle record updated successfully.");
        } else {
            System.out.println("No record found with Vehicle ID: " + Vehicle.getVehicle_id());
        }        
        stmt.close();
        } catch(SQLException e){
            e.printStackTrace();     
        }
    }
    
}