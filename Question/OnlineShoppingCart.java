package Question;

import java.util.ArrayList;

public class OnlineShoppingCart {
    //8. Online Shopping Cart (Composition, ArrayList and object interaction)
    // Create Product with ID, name and price. Create ShoppingCart that stores Product objects in an ArrayList. Implement addProduct(), displayProducts() and calculateTotal(). Add at least three products.

}
class Product{
    int id;
    String name;
    double price;
}
class ShoppingCart extends Product{
    ArrayList<Product> products = new ArrayList<>();

    void addProduct(){

    }
}