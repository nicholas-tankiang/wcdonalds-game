import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// dialogue will be located in a separate folder called "Dialogue"
// Every file represents one combination of Customer Type, Dialogue Type
// ex: normal-intro.txt is for normal type, and only contains rows of introduction lines for that type
// a randomizer function will randomly select a number up to the number of rows in the file
public class DialogueHandler{

    private Random random;

    public DialogueHandler(){
        this.random = new Random();
    }

    // line containing the intro and order
    // stores new customer, sets stage to INTRO, returns an intro line
    // current min viability: every customer uses "normal"-type files
    public String startCustomer(Customer customer) {
        // object check: missing customer/order is code bug (shouldnt happen)
        if (customer == null || customer.getOrder() == null || customer.getOrder().isEmpty()){
            throw new IllegalArgumentException("Customer needs non-empty order");
        }

        // replace normal-intro with random choice later
        String line = pickLine("normal-intro.txt");
        String orderText = formatOrder(customer.getOrder());

        // look for {order} inside of the txt file
        if (line.contains("{order}")) {
            return line.replace("{order}", orderText);
        }
        // placeholder, adding order to end of line
        return line + " " + orderText;
    }

    // what customer says after order submitted
    public String getOutroLine(boolean success) {
        if (success) {
            return pickLine("normal-success.txt");
        }
        // default
        return pickLine("normal-failure.txt");
    }

    // read matching file and return one random row
    private String pickLine(String filename) {
        File file = new File("Dialogue", filename);
        List<String> lines = new ArrayList<>();

        // NOTE! "reader" must be declared outside outside the try, or "finally" cannot see it! 
        // WILL ERROR OTHERWISE!
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line.trim());
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read dialogue file: " + file.getPath());
            System.out.println("Reason: " + e.getMessage());
            return "...";
        } finally {
            // "finally" used so it runs even if reading file doesnt work, even after the return above
            // remember its necessary for properly closing file! ! !
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Could not close dialogue file: " + file.getPath());
                }
            }
        }

        if (lines.isEmpty()) {
            System.out.println("Dialogue file is empty:" + file.getPath());
            return "...";
        }

        return lines.get(random.nextInt(lines.size()));
    }

    // turn order into text, ex: "2 Burger, 1 Cola and 3 Fries"
    // is a string like toString usually is
    private String formatOrder(List<ItemOrder> order){
        String text = "";

        for (int i = 0; i < order.size(); i++) {
            // separator before every item except first
            if (i > 0) {
                if (i == order.size() - 1) {
                    text += " and ";
                } else {
                    text += ", ";
                }
            }

            ItemOrder item = order.get(i);
            text += item.getQuantity() + " " + item.getItem().toString();
        }

        return text;
    }

}
