package Question;

public class VarangsMethod {
    public static void main(String[]args){
        // Varangs obj1 = new Varangs(10);
        // Varangs obj2 = new Varangs(10, 20);
        // Varangs obj3 = new Varangs(10, 20, 30);

    }
}
class Varangs{
     Varangs(int... number){
        int total = 0;
        for (int n : number){
            total += n;
        }
        System.out.println("Total Sum is: " + total);
    }
}