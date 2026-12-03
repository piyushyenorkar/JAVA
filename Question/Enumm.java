package Question;

public class Enumm {
    public static void main(String[] args) {
        // Print all the values of the OrderStatus enum
        for (OrderStatus status : OrderStatus.values()){
        System.out.println(status + " ordinal: " + status.ordinal());
    }    
        //print single value of the OrderStatus enum
        OrderStatus status = OrderStatus.SHIPPED;
        System.out.println("Single value: " + status);

        // Switch statement using enum
        switch (status) {
            case PENDING:
                System.out.println("Order is pending.");
                break;
            case SHIPPED:
                System.out.println("Order has been shipped.");
                break;
            case DELIVERED:
                System.out.println("Order has been delivered.");
                break;
            case CANCELLED:
                System.out.println("Order has been cancelled.");
                break;
            default:
                System.out.println("Unknown order status.");
        }

}}
enum OrderStatus{
    PENDING, SHIPPED, DELIVERED, CANCELLED
}