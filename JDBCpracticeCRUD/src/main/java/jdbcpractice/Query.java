package jdbcpractice;

public class Query {

    static String Insert = "INSERT INTO car_challan_details (Vehicle_id, Brand, Chais_number, Total_challans, Challan_category, Challan_category_amount, Total_amount, Vehicle_owner_name, Vehicle_owner_mobile_no) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

    static String Select = "SELECT * FROM car_challan_details";

    static String Update = "UPDATE car_challan_details SET Brand = ?, Chais_number = ?, Total_challans = ?, Challan_category = ?, Challan_category_amount = ?, Total_amount = ?, Vehicle_owner_name = ?, Vehicle_owner_mobile_no = ? WHERE Vehicle_id = ?";

    static String Delete = "DELETE FROM car_challan_details WHERE Vehicle_id = ?";

}

