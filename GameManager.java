import java.util.List;
import java.util.Random;
import javax.swing.Timer;

public class GameManager{
    private static final int ORDER_TIME_SECONDS = 30; //will probably change this to be dynamic(?)
    // change for how many strikes before game end
    private static final int MAX_FAILURES = 3;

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

    //not sure if can call view yet
    public GameManager(GameView view, DialogueHandler dialogue) {}

    //=======-=============
    // Methods that UI can call
    //=======-=============

    // records time start, spawns first customer
    public void startGame(){

    }

    // Enter key press, switches on dialogue.getStage():
    // Stage.INTRO -> showOrder(), ORDER -> ignore, OUTRO -> next customer or game over
    public void onAdvancePress(){

    }

    // Submit button
    // should only be accepted during the ORDER stage
    public void onSubmit(List<ItemOrder> submittedOrder){

    }

    //=======-=============
    // Customer flow methods
    //=======-=============

    // Creates a customer and shows their picture and the line from
    // dialogue.startCustomer(customer)
    //disables submit
    private void bringInNextCustomer(){};

    // pick type and random order, then returns the new customer
    private Customer createCustomer(){};

    // pick (uniformly) at random from CustomerType.values()
    private CustomerType pickCustomerType(){};

    // build a random order sized by getOrderSize() with no repeated item lines
    private List<ItemOrder> generateOrder();

    // show dialogue.getOrderLine() and enables submit and starts the timer
    private void showOrder();

    // timer stuff
    // set secondsLeft to limit, updates view and restarts timer
    private void startOrderTimer();

    // runs each second: counts down and at 0 resolves the order as failed
    private void onTimerTick();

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