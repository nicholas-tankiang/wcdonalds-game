import java.util.List;
// 

// each item order only represents a single line of an order (item, quantity)
// ex: cheeseburger, 3
public class ItemOrder{
    // PS add fooditem class later
    private FoodItem item;
    private int quantity;

    // must check for strange/negative quantities(?)! 
    // not sure if exception needed since its not a user entry
    public ItemOrder(FoodItem item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }

    //get and set methods here

    // when button tapped, add quantity (not sure if should be in this class)
    public void addQuantity(int amount){

    }

    //public boolean equals();
    // not sure how to implement

    // turn the order into a string (in case dialogue handler doesnt do it i guess)
    public String toString(){
        return "";
    }

}