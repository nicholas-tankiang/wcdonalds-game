import java.io.IOException;
import java.util.List;
import java.util.Random;

// dialogue will be located in a separate folder called "Dialogue"
// Every file represents one combination of Customer Type, Dialogue Type
// ex: normal-intro.txt is for normal type, and only contains rows of introduction lines for that type
// a randomizer function will randomly select a number up to the number of rows in the file
public class DialogueHandler{

    //which line t pick
    public enum LineType {
        INTRO, ORDER, SUCCESS, FAILURE
    }

    //current stage of the order in-game
    public enum Stage {
        INTRO, ORDER, OUTRO
    }

    private Random random;
    private Customer currentCustomer;
    // lets UI decide what a click on the text box should do
    private Stage stage;

    //public DialogueHandler(); placeholder, there is nothing to pass to const honestly

    //stores new customer, sets stage to INTRO, returns an intro line
    public String startCustomer(Customer customer) throws IOException{
        return "";
    }

    // set stage to ORDER, return an order line with {order} filled in
    public String getOrderLine() throws IOException{
        return "";
    }

    // set stage to OUTRO, returns a success or failure line
    public String getOutroLine(boolean success) throws IOException{
        return "";
    }

    public Stage getStage(){
        // check if this works because no const
        return this.stage;
    }

    // read matching file and return one random row
    private String pickLine(LineType lineType) throws IOException{
        return "";
    }

    // turn order into text, ex: "2 Burger, 1 Cola and 3 Fries"
    private String formatOrder(List<ItemOrder> order){
        return "";
    }

}