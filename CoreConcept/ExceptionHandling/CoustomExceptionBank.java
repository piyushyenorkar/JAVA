package CoreConcept.ExceptionHandling;

public class CoustomExceptionBank {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        try {
            account.withdrawal(6000);
        } catch(InsufficientBalanceException e){
            System.out.println(e.getMessage());
        }
    }
}
// class Exception {

// }
class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String message){
        super(message);
    }
}
class BankAccount{
    double balance = 5000;

    public void withdrawal(double amount)
        throws InsufficientBalanceException {
            if (amount <= 0){
                throw new IllegalArgumentException("Amount must be better than zero");
            }
            if (amount > balance){
                throw new InsufficientBalanceException("Insufficient Balance. Available " + balance);
            }
            balance -= amount;
            System.out.println("Withdrawal successfull. Available " + balance);
        }
    }
