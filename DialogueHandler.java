import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;

// dialogue will be located in a separate folder called "Dialogue"
// Every file represents one combination of Customer Type, Dialogue Type
// ex: normal-intro.txt is for normal type, and only contains rows of introduction lines for that type
// a randomizer function will randomly select a number up to the number of rows in the file
public class DialogueHandler{

    //which line t pick
    public enum LineType {
        INTRO, SUCCESS, FAILURE
    }

    //current stage of the order in-game
    public enum Stage {
        INTRO, ORDER, OUTRO
    }

    private Random random;
    private Customer currentCustomer;
    // lets UI decide what a click on the text box should do
    private Stage stage;

    public DialogueHandler(){
        this.random = new Random();
    }


    //stores new customer, sets stage to INTRO, returns an intro line
    public String startCustomer(Customer customer) throws IOException{
        this.currentCustomer = customer;
        this.stage = Stage.INTRO;
        return pickLine(LineType.INTRO);
    }

    // set stage to ORDER
    public String startOrderStage(){
        if (currentCustomer == null){
            throw new IllegalStateException("No cusotmer.");
        }
        this.stage = Stage.ORDER;
    }

    // set stage to OUTRO, returns a success or failure line
    public String getOutroLine(boolean success) throws IOException{
        this.stage = Stage.OUTRO;
        return pickLine(success ? LineType.SUCCESS : LineType.FAILURE);

    }

    public Stage getStage(){
        // check if this works because no const
        return this.stage;
    }

    // read matching file and return one random row
    private String pickLine(LineType lineType) throws IOException{
        String fileName;
       switch(lineType) {
           case INTRO:
               fileName = "normal-intro.txt";
               break;
           case SUCCESS:
               fileName = "normal-success.txt";
               break;
           case FAILURE:
               fileName = "normal-failure.txt";
               break;
           default:
               throw new IllegalArgumentException("Unknown line: " + lineType);

       }
       File file = new File("Dialogue", fileName);
       List<String> lines = new ArrayList<>();
       try (BufferedReader reader = new BufferedReader(new FileReader(file))){
           String line;
           while ((line = reader.readLine()) != null) {
               if (!line.trim().isEmpty()){
                   lines.add(line.trim());

               }
           }
       }
       if (lines.isEmpty()){
           return ". . .";
       }
       return lines.get(random.nextInt(lines.size()));

    }

    /* turn order into text, ex: "2 Burger, 1 Cola and 3 Fries"
    private String formatOrder(List<ItemOrder> order){
        return "";
    }

     */

}
