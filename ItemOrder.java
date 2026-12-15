// NOTE: This class represents A SINGLE LINE ITEM ONLY
// Line item example: Coke, 2
// A full order is a List<ItemOrder>, or a List (like an array) object

// customers order: GameManager generates a List<ItemOrder> and stores it in Customer
// player order: the UI builds a separate List<ItemOrder> from button taps
// GameManager calls ItemOrder.sameOrder(requested, submitted) on the two lists

import java.util.List;

public class ItemOrder{
    private FoodItem item;
    private int quantity;

    // must check for strange/negative quantities(?)! 
    // not sure if exception needed since its not a user entry
    public ItemOrder(FoodItem item, int quantity){
        if (item == null || quantity < 1){
            throw new IllegalArgumentException("Bad item order");
        }
        this.item = item;
        this.quantity = quantity;
    }

    public FoodItem getItem(){
        return this.item;
    }
    public int getQuantity(){
        return this.quantity;
    }

    // set the quantity of an item in an order, where 0 removes the item
    public static void setItem(List<ItemOrder> order, FoodItem item, int quantity){
        for (int i = 0; i < order.size(); i++) {
            if (order.get(i).getItem() == item) {
                if (quantity <= 0){
                    order.remove(i);
                } else {
                    order.set(i, new ItemOrder(item, quantity));
                } 
                return;
            }
        }

        if (quantity > 0){
            order.add(new ItemOrder(item, quantity));
        }
    }

    // need countOf for sameOrder quantity check
    private static int countOf(List<ItemOrder> order, FoodItem item){
        int total = 0;
        // using enhanced loop because easier with enum check
        // for each element in order, make an ItemOrder reference called "line"
        for (ItemOrder line : order){
            if (line.getItem() == item){
                total += line.getQuantity();
            }
        }
        return total;
    }

    // returns true if orders contain same item in same quantities
    public static boolean sameOrder(List<ItemOrder> orderA, List<ItemOrder> orderB){
        // using enhanced loop because easier with enum check
        // for each enum element (.values) in FoodItem, make an FoodItem reference called "item"
        for (FoodItem item : FoodItem.values()){
            if (countOf(orderA, item) != countOf(orderB, item)){
                return false;
            }
        }
        return true;
    }

    // turn the order into a string (in case dialogue handler doesnt do it i guess)
    public String toString(){
        return item + " " + quantity;
    }

}

