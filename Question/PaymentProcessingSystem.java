package Question;

public class PaymentProcessingSystem {
    //7. Payment Processing System (Abstraction, abstract classes and overriding)
    //Create an abstract Payment class with amount and an abstract makePayment(). Implement CreditCardPayment, UPIPayment and CashPayment, each with its own payment behavior.
    public static void main(String[] args) {
        Payment obj;
        obj = new CreditCardPayment(900);
        obj.makePayment();
        obj = new UPIPayment(900);
        obj.makePayment();
        obj = new CashPayment(900);
        obj.makePayment();
    }
}
abstract class Payment {
    double amount;
    Payment(double amount){
        this.amount = amount;
    }

    abstract void makePayment();
}
class CreditCardPayment extends Payment{
    CreditCardPayment(double amount){
        super(amount);
    }
    @Override 
    void makePayment(){
        System.out.println("Credit Card pay: " + amount);
    }
}
class UPIPayment extends Payment{
    UPIPayment(double amount){
        super(amount);
    }
    @Override 
    void makePayment(){
        System.out.println("UPI Payment pay: " + amount);
    }
}
class CashPayment extends Payment{
    CashPayment(double amount){
        super(amount);
    }
    @Override 
    void makePayment(){
        System.out.println("Cash Payment pay: " + amount);
    }
}

