import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.border.Border;

// implements gameview so gamemanager tells class what to show
public class UIMenu extends JFrame implements ActionListener, GameView {

    // temp limit for largest selectable quantity player can input for one item
    private static final int MAX_INPUT;
    // width/height of customer picture (pixels) (temp)
    private static final int IMAGE_SIZE = 180;

    // category selection buttons
    private JButton mainBtn;
    private JButton sidesBtn;
    private JButton drinksBtn;

    // ORDER BUTTONS
    private JButton clear;
    private JButton submit;

    // holds item buttons of selected category (basically subitems)
    private JPanel centerPanel;

    // MOVED PANELS/OTHER ITEMS TO OUTSIDE OF UI MENU!
    // ongoing current order
    private JTextArea orderArea;
    // customer dialogue
    private JTextArea dialogueArea;
    private JLabel customerImage;
    // tells player when to press enter
    private JLabel hintLabel;

    // players order (NOT THE CUSTOMER'S ORDER!)
    private List<ItemOrder> playerOrder = new ArrayList<>();
    // for running the game
    private GameManager game;

    // MOVING THIS TO INSIDE UIMENU!
    // menu items
    // private JButton chubBurger;
    // private JButton diebeticWcDouble;
    // private JButton healthyCheeseBurger;
    // private JButton marinera;
    // private JButton bluecheese;
    // private JButton fries;
    // private JButton toppings;
    // private JButton brownies;
    // private JButton soda;
    // private JButton water;
    // private JButton juice;

    public UIMenu() {
        game = new GameManager(this);
        // CHANGE THIS COLOR IF NEEDED LATER! (might also call it leftpanel color if needed?)
        Color blue = new Color(0, 100, 150);

        // left panel (CATEGORY BUTTONS)
        JPanel leftPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        leftPanel.setBackground(blue);
        leftPanel.setPreferredSize(new Dimension(110, 0));

        // setup
        mainBtn = new JButton("Main");
        sidesBtn = new JButton("Sides");
        drinksBtn = new JButton("Drinks");

        leftPanel.add(mainBtn);
        leftPanel.add(sidesBtn);
        leftPanel.add(drinksBtn);

        // center panel (subitems)
        centerPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        centerPanel.setBackground(Color.ORANGE);

        // right panel (order list, clear, submit)
        JPanel rightPanel = new JPanel(new BorderLayout(0, 5));
        rightPanel.setBackground(blue);
        rightPanel.setPreferredSize(new Dimension(220, 0));
        orderArea = createTextArea();
        orderArea.setBorder(BorderFactory.createTitledBorder("Order"));
        clear = createButton("CLEAR");
        submit = createButton("SUBMIT");
        JPanel orderButtons = new JPanel(new GridLayout(1, 2, 5, 0));
        orderButtons.add(clear);
        orderButtons.add(submit);
        rightPanel.add(orderArea, BorderLayout.CENTER);
        rightPanel.add(orderArea, BorderLayout.SOUTH);

        // bottom panel: text box, customer picture on right of it
        JPanel bottomPanel = new JPanel(new BorderLayout());
        dialogueArea = createTextArea();
        dialogueArea.setFont(new Font("SansSerif", Font.PLAIN, 16));
        dialogueArea.setBorder(BorderFactory.createTitledBorder("Customer"));
        hintLabel = new JLabel(" ");
        customerImage = new JLabel("", SwingConstants.CENTER);
        customerImage.setPreferredSize(new Dimension(IMAGE_SIZE, IMAGE_SIZE));
        bottomPanel.add(dialogueArea, BorderLayout.CENTER);
        bottomPanel.add(hintLabel, BorderLayout.SOUTH);
        bottomPanel.add(customerImage, BorderLayout.EAST);

        // put the panels together
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.EAST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);
        this.add(mainPanel);

        // every button

        // PLACEHOLDER (NOT IMPLEMENTED YET)
        setUpEnterKey();

        // start showing main items
        showMainItems();

        // create button that reports clicks to actionPerformed
        private JButton createButton(String text){
            JButton button = new JButton(text);
            // dont let enter key press buttons ! ! !
            button.setFocusable(false);
            button.addActionListener(this);
            return button;
        }

        // read only box that wraps really long lines
        // text breaks if this is not used/working ! ! ! !
        private JTextArea createTextArea(){
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFocusable(false);
            area.setLineWrap(true);
            area.setWrapStyleWord(true);
            return area;
        }

        // make enter advance the game wherever pressed in window
        private void setUpEnterKey(){
            getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ENTER"), "advance");
            getRootPane().getActionMap().put("advance", new AbstractAction() {
                public void actionPerformed(ActionEvent e){
                    game.onAdvancePressed();
                }
            });
        }

        //three menu categories
        private void showMainItems() {
            showItems(FoodItem.CHEESEBURGER, FoodItem.CHUBBURGER, FoodItem.TURKEYSUB, FoodItem.URANIUM);
        }

        private void showSideItems() {
            showItems(FoodItem.CHEEZYFRIES, FoodItem.BROWNIES);
        }

        private void showDrinkItems() {
            showItems(FoodItem.SODA, FoodItem.WATER, FoodItem.JUICE);
        }

        //clears center panel, adds button for each item, redraws
        // MUST USE "..." OR DOESNT WORK! TOO LONG TO ADD ARRAYS EVERY TIME!
        private void showItems(FoodItem... items){
            centerPanel.removeAll();
            for (FoodItem item : items) {
                JButton button = createButton(getItemName(item));
                // REMEMBERS WHICH ITEM BUTTON IS FOR !
                button.setActionCommand(item.name());
                centerPanel.add(button);
            }
            centerPanel.validate();
            centerPanel.repaint();
        }

        // how get item names for each item? 
        // use func to get names for items
        private String getItemName(FoodItem item){
            switch (item){
                case SODA: return "Soda";
                case WATER: return "Water";
                case JUICE: return "Juice";
                case CHEESEBURGER: return "'Healthy Cheese Burger'";
                case URANIUM: return "Uranium";
                case CHUBBURGER: return "Chub Burger";
                case CHEEZYFRIES: return "Cheezy Fries";
                case BROWNIES: return "Brownies";
                case TURKEYSUB: return "Turkey Sub";
                // just in case
                default: return item.name();
            }
        }

        // --main actionPerformed --
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == mainBtn) {
                showMainItems();
            } else if (e.getSource() == sidesBtn) {
                showSideItems();
            } else if (e.getSource() == drinksBtn) {
                showDrinkItems();
            } else if (e.getSource() == clear) {
                clearOrder();
            } else if (e.getSource() == submit) {
                game.onSubmit(playerOrder);
            } else {
                // any other button is an item button
                askQuantity(FoodItem.valueOf(e.getActionCommand()));
            }
        }

        // asks how many of an item the player wants, then updates the order
        private void askQuantity(FoodItem item) {
            String input = JOptionPane.showInputDialog(this,
                    "How many " + getItemName(item) + "? (0 removes it)");
            if (input == null) {
                // case player pressed Cancel
                return; 
            }
            try {
                int quantity = Integer.parseInt(input.trim());
                if (quantity < 0 || quantity > MAX_INPUT) {
                    showInputError();
                    return;
                }
                ItemOrder.setItem(playerOrder, item, quantity);
                updateOrderArea();
            } catch (NumberFormatException ex) {
                // input was not a whole number
                showInputError(); 
            }
        }

        private void showInputError() {
            JOptionPane.showMessageDialog(this, "Please enter a whole number from 0 to " + MAX_INPUT + ".");
        }

        // rewrites the order list, one line per item
        private void updateOrderArea() {
            String text = "";
            for (ItemOrder line : playerOrder) {
                text += line.getQuantity() + " x " + getItemName(line.getItem()) + "\n";
            }
            orderArea.setText(text);
        }

        //=======-=============
        // GameView methods called by GameManager 
        //=======-=============

        // show the customer picture or a placeholder if the file missing
        public void showCustomer(String imagePath) {
            ImageIcon icon = new ImageIcon(imagePath);
            if (icon.getIconWidth() > 0) {
                Image scaled = icon.getImage().getScaledInstance(
                        IMAGE_SIZE, IMAGE_SIZE, Image.SCALE_SMOOTH);
                customerImage.setIcon(new ImageIcon(scaled));
                customerImage.setText("");
            } else {
                customerImage.setIcon(null);
                customerImage.setText("[no image]");
            }
        }

        // replace the text box contents
        public void showDialogue(String text) {
            dialogueArea.setText(text);
        }

        // turns Submit on or off
        //while it is off, show the enter hint
        public void setSubmitEnabled(boolean enabled) {
            submit.setEnabled(enabled);
            hintLabel.setText(enabled ? " " : "Press Enter to continue");
        }

        // empties the player's order
        public void clearOrder() {
            playerOrder.clear();
            updateOrderArea();
        }

        // no order timer yet, this does nothing atm 
        // public void showTimeLeft(int seconds) {
        // }

        // shows the survival time, then closes the game
        public void showGameOver(int survivalSeconds) {
            JOptionPane.showMessageDialog(this,
                    "GAME OVER\nYou survived " + survivalSeconds + " seconds.");
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        // initially was going to run with gigantic outer while loop, but doesnt work for some reason
        // following Swing recommended guide for GUI components for eventdispatchthread instead to deal with gui issues
        // from CompOrg class: runs swing windows on Swing's own thread
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                UIMenu frame = new UIMenu();
                frame.setTitle("WC Donalds ^__^");
                frame.setSize(900, 600);
                frame.setLocationRelativeTo(null);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setVisible(true);
                frame.game.startGame(); // first customer
            }
        });
    }
}
