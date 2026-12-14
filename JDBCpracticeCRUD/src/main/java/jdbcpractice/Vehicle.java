package jdbcpractice;

public class Vehicle {
    private int Vehicle_id;
    private String Brand;
    private int Chais_number;
    private int Total_challans;
    private String Challan_category;
    private int Challan_category_amount;
    private int Total_amount;
    private String Vehicle_owner_name;
    private long Vehicle_owner_mobile_no;

    Vehicle(int Vehicle_id, String Brand, int Chais_number, int Total_challans, String Challan_category, int Challan_category_amount, int Total_amount, String Vehicle_owner_name, long Vehicle_owner_mobile_no) {
        this.Vehicle_id = Vehicle_id;
        this.Brand = Brand;
        this.Chais_number = Chais_number;
        this.Total_challans = Total_challans;
        this.Challan_category = Challan_category;
        this.Challan_category_amount = Challan_category_amount;
        this.Total_amount = Total_amount;
        this.Vehicle_owner_name = Vehicle_owner_name;
        this.Vehicle_owner_mobile_no = Vehicle_owner_mobile_no;
    }

    public int getVehicle_id() {
        return Vehicle_id;
    }
    public String getBrand() {
        return Brand;
    }
    public int getChais_number() {
        return Chais_number;
    }
    public int getTotal_challans() {
        return Total_challans;
    }
    public String getChallan_category() {
        return Challan_category;
    }
    public int getChallan_category_amount() {
        return Challan_category_amount;
    }
    public int getTotal_amount() {
        return Total_amount;
    }
    public String getVehicle_owner_name() {
        return Vehicle_owner_name;
    }
    public long getVehicle_owner_mobile_no() {
        return Vehicle_owner_mobile_no;
    }
}
