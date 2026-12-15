import java.util.List;
import java.util.Random;
import javax.swing.Timer;
import java.util.ArrayList;
import java.util.Collections;

public class GameManager{
    // change this for how many strikes before game end
    private static final int MAX_FAILURES = 3;
    // change this for max selectable quantity 
    private static final int MAX_QUANTITY = 3;
    // default number of different items per order
    private static final int MAX_LINES = 4;
    // how much larger an order gets every order (?)
    private static final int ORDER_LINES_GROWTH = 3;

    private static final int ORDER_TIME_SECONDS = 30; //will probably change this to be dynamic(?)

    // generic ui ref
    // NOTE! THE UI CLASS SHOULD USE "IMPLEMENTS GAMEVIEW"!
    private GameView view;
    private DialogueHandler dialogue;
    private Random random;

    //=======-=============
    // Current customer/visit/instance(?)
    //=======-=============
    private Customer currentCustomer;
    // javax.swing.Timer. Ticks once a second
    private Timer orderTimer;
    // time left current order
    private int secondsLeft;

    //persistent across entire game
    private int successCount; //tracks successful orders if stat needed
    private int failureCount;
    private long startTimeMilis; // tracks survival time (maybe? might not use)
    private boolean gameOver; // game end tracker

    // true after submit, until Enter press brings next customer
    private boolean waitingForNextCustomer;

    //not sure if can call view yet
    public GameManager(GameView view) {
        this.view = view;
        this.dialogue = new DialogueHandler();
        this.random = new Random();
    }

    //=======-=============
    // Methods that UI can call
    //=======-=============

    // records time start, spawns first customer
    // UI should call this to start game ! ! !
    public void startGame(){
        failureCount = 0;
        successCount = 0;
        gameOver = false;
        startTimeMilis = System.currentTimeMillis();
        waitingForNextCustomer = false;
        currentCustomer = null;
        nextCustomer();
    }

    // Enter key press, switches on dialogue.getStage():
    // Stage.INTRO -> showOrder(), ORDER -> ignore, OUTRO -> next customer or game over
    // UI should call this when enter is pressed
    public void onAdvancePressed(){
        // enter is ignored while customer is waiting for order
        if (gameOver || !waitingForNextCustomer) {
            return;
        }
        // fail condition
        if (failureCount >= MAX_FAILURES){
            endGame();
        } else {
            nextCustomer();
        }
    }

    // Submit button
    // should only be accepted during the ORDER stage
    public void onSubmit(List<ItemOrder> submittedOrder){
        // block double submits, and submits before game starts
        if (gameOver || waitingForNextCustomer || currentCustomer == null){
            return; 
        }
        // block empty order submit
        if (submittedOrder.isEmpty()){
            return;
        }
        boolean success = ItemOrder.sameOrder(currentCustomer.getOrder(), submittedOrder);
        if (!success){
            failureCount++;
        }
        successCount++;

        waitingForNextCustomer = true;
        // tell ui to grey out the Submit button, until nextCustomer() call
        view.setSubmitEnabled(false);
        // get random success line, then give String to UI
        view.showDialogue(dialogue.getOutroLine(success));
    }

    //=======-=============
    // Customer flow methods
    //=======-=============

    // Creates a customer and shows their picture and the line from
    // dialogue.startCustomer(customer)
    //disables submit
    private void nextCustomer(){
        // type; Select random type from range of enum CustomerType's length
        CustomerType type = CustomerType.values()[random.nextInt(CustomerType.values().length)];
        List<ItemOrder> order = generateOrder();
        currentCustomer = new Customer(type, order, imagePath(type));
        
        // UI calls
        view.clearOrder();
        view.showCustomer(currentCustomer.getImagePath());
        view.showDialogue(dialogue.startCustomer(currentCustomer));
        view.setSubmitEnabled(true);
    };

    // build a random order sized by getOrderSize() with no repeated item lines
    // order size grows as customers are served
    private List<ItemOrder> generateOrder() {
        int lines = 1 + successCount / (ORDER_LINES_GROWTH);
        if (lines > MAX_LINES){
            lines = MAX_LINES;
        }
        if (lines > FoodItem.values().length) {
            lines = FoodItem.values().length;
        }

        // shuffle all items, take first few to prevent repeats
        List<FoodItem> items = new ArrayList<>();
        for (FoodItem item : FoodItem.values()) {
            items.add(item);
        }
        Collections.shuffle(items, random);

        List<ItemOrder> order = new ArrayList<>();
        for (int i = 0; i < lines; i++){
            int quantity = 1 + random.nextInt(MAX_QUANTITY);
            order.add(new ItemOrder(items.get(i), quantity));
        }

        return order;
    }

    // PLACEHOLDER! CHANGE TO ACTUAL FILE NAMES LATER! 
    // not sure how to handle customer type selects yet
    private String imagePathFor(CustomerType type) {
        return "images/" + type.name().toLowerCase() + ".png";
    }

    private void endGame() {
        gameOver = true;
        view.setSubmitEnabled(false);
        int seconds = (int)((System.currentTimeMillis() - startTimeMilis) / 1000);
        view.showGameOver(seconds);
    }


    //=======-=============
    // Timer stuff (check later)
    //=======-=============

    // set secondsLeft to limit, updates view and restarts timer
    // private void startOrderTimer();

    // runs each second: counts down and at 0 resolves the order as failed
    // private void onTimerTick();

    //=======-=============
    // Checks
    //=======-=============
    // compares submission with the customers order using ItemOrder
    private boolean isOrderCorrect(List<ItemOrder> submittedOrder);

    // shared path for submit and timeout: stops the timer, disables Submit,
    // updates counters, shows dialogue.getOutroLine(success) and triggers any effects.
    private void resolveOrder(boolean success);


    private int getOrderSize();
    // (tentative) Decides from time survived and failures whether 
    // horror events happen... or something idk
    private void maybeTriggerStrangeEvent();

    //=======-=============
    // Game over methods
    //=======-=============

    //true when failure count reaches MAX_FAILURES
    private boolean isGameOver();
    // seconds counter since game start (not sure how to use for yet)
    // tentative name
    private int getSurvivalSeconds();
    // stop timer, set game over, gives View the survival time
    private void endGame();
}