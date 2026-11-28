package OOP.ClassWork;

public class PaymentPolymorphism {
    public static void main(String[] args) {
        // complecated way 
        // payment payment; or below 
        payment payment = new payment();
        payment.pay(3400);
        payment = new cardpayment();
        payment.pay(1500);
        payment = new upipayment();
        payment.pay(1900);
    }
}
class payment {
    void pay(double amount){
        System.out.println("generic payments: " + amount);
    }
}
class cardpayment extends payment {
@Override 
    void pay(double amount){
        System.out.println("paid by card: " + amount);
    }
}
class upipayment extends payment {
@Override 
    void pay(double amount){
        System.out.println("paid by upi: " + amount);
    }
}

