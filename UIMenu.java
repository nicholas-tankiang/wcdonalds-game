import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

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
        // left panel
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0, 100, 150));
        leftPanel.setPreferredSize(new Dimension(100, 400));

        // right panel
        JPanel rightPanel = new JPanel();
        rightPanel.setPreferredSize(new Dimension(100, 400));
        rightPanel.setBackground(new Color(0, 100, 150));

        // center panel
        centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3, 3, 10, 30));
        centerPanel.setBackground(Color.ORANGE);

        // bottom panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setPreferredSize(new Dimension(600, 100));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(new JLabel("Customer:"));

        // put the panels together
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(leftPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.EAST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        // every button
        mainBtn = new JButton("Main");
        sidesBtn = new JButton("Sides");
        drinksBtn = new JButton("Drinks");
        clear = new JButton("CLEAR");
        chubBurger = new JButton("Chub Burger");
        diebeticWcDouble = new JButton("Diebetic WC Double");
        healthyCheeseBurger = new JButton("'Healthy Cheese Burger'");
        marinera = new JButton("Marinera");
        bluecheese = new JButton("Bluecheese");
        fries = new JButton("Fries");
        toppings = new JButton("Toppings");
        brownies = new JButton("Brownies");
        soda = new JButton("Soda");
        water = new JButton("Water");
        juice = new JButton("Juice");

        leftPanel.add(mainBtn);
        leftPanel.add(sidesBtn);
        leftPanel.add(drinksBtn);
        rightPanel.add(clear);

        // listen to the buttons that change the center panel
        mainBtn.addActionListener(this);
        sidesBtn.addActionListener(this);
        drinksBtn.addActionListener(this);
        clear.addActionListener(this);
        this.add(mainPanel);

        // start by showing the Main items
        showItems(chubBurger, diebeticWcDouble,healthyCheeseBurger);
    }

    // clears the center panel, adds the given buttons, and redraws
    private void showItems(JButton... items) {
        centerPanel.removeAll();
        for (JButton item : items) {
            centerPanel.add(item);
        }
        centerPanel.revalidate();
        centerPanel.repaint();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == mainBtn) {
            showItems(chubBurger,diebeticWcDouble,healthyCheeseBurger);
        } else if (e.getSource() == sidesBtn) {
            showItems(fries, toppings, brownies,marinera,bluecheese);
        } else if (e.getSource() == drinksBtn) {
            showItems(soda, water, juice);
        }
    }

    public static void main(String[] args) {
        UIMenu frame = new UIMenu();
        frame.setTitle("WC Donalds ^__^");
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
