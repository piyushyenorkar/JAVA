package Question;

public class BankAccountManagement {
    //2. Bank Account Management (Encapsulation, constructors and methods)
    //Create a BankAccount class with account number, holder name and a private balance. Initialize it using a constructor. Implement deposit, withdrawal and balance display. Reject non-positive transactions and prevent withdrawal when funds are insufficient.
    public static void main(String[] args) {
        bankAccount obj = new bankAccount(9879, "Piyush", 10000);
        obj.deposit(2000);
        obj.deposit(-77);
        obj.withdrawal(1500);
        obj.withdrawal(50000);
        obj.display();
    }
}
class bankAccount {
    private int accNumber;
    private String holderName;
    private int pvtBalance;

    bankAccount(int accNumber, String holderName, int pvtBalance){
        this.accNumber = accNumber;
        this.holderName = holderName;
        this.pvtBalance = pvtBalance;
    }

    void deposit(double amount){
        if (amount <= 0){
        System.out.println("non-positive transactions rejected");
        }else {
        pvtBalance += amount;
        System.out.println("Transaction Successfull");    
    }
    }

    void withdrawal(double amount){
        if (amount <= 0){
        System.out.println("non-positive transactions rejected");
        }else if (amount > pvtBalance){
        System.out.println("insufficient fund");
        }else {
            pvtBalance -= amount;
        System.out.println("Transaction Successfull"); 
        }
    }
    

    void display(){
        System.out.println(accNumber + " | " + holderName + " | Balance: "+ pvtBalance);
    }
}