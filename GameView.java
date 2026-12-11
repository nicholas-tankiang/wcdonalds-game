// STUFF GameManager wants UI to do, UI class should use "implements GameView"! ! !

public interface GameView{
    // generic strange events list, NOT IMPLEMENTED YET!
    enum StrangeEvent {
        SCREEN_FLICKER, IMAGE_CHANGE, MENU_SHUFFLE
    }

    // show customer-picture at this path
    void showCustomer(String imagePath){

    }

    //replace the text box contents
    void showDialogue(String text){

    }

    // enable/disable submit button
    void setSubmitEnabled(boolean enabled){

    }

    // empty player order list
    void clearOrder(){

    }

    // not sure if needed, show remaining time
    void showTimeLeft(int seconds){

    }

    // change this later, change "something" to match failure count
    // void showWarningLevels(int failures);

    // visual effect placeholder
    // void playStrangeEvent(StrangeEvent event);

    // show game over screen (input survivalSeconds in case need display it)
    void showGameOver(int survivalSeconds){

    }

}