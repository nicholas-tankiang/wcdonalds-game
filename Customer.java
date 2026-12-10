import java.util.List;

public class Customer{
    // Customers have types that define their behaviour
    // Behaviour currently:
    // -Selects dialogue from the dialogue list array. Each customer outputs: 
    // --[intro dialogue] 
    // --[order information] + [ItemOrder quantity]
    // --[outro success dialogue]
    // --OR
    // --[outro order failure dialogue]
    // -Selects the (type?) of customer picture

    // enum since there are only set categories
    public enum CustomerType {
        NORMAL, ANGRY, INSANE, DREAMSGUY 
    }

    private CustomerType type;
    private List<ItemOrder> order;
    private String imagePath;

    public Customer(CustomerType type, List<ItemOrder> order, String imagePath){
        this.type = type;
        this.order = order;
        this.imagePath = imagePath;
    }

    public CustomerType getType(){
        return this.type;
    }
    public List<ItemOrder> getOrder(){
        return this.order;
    }
    public String getImagePath(){
        return this.imagePath;
    }

    public void setCustomerType(CustomerType type){
        this.type = type;
    }
    public void setOrder(List<ItemOrder> order){
        this.order = order;
    }
    public void setImagePath(String imagePath){
        this.imagePath = imagePath;
    }
    

}