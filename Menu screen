


import java.awt.*;
import java.util.Scanner;
import java.awt.event.ActionListener;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;


public class UIMenu extends JFrame {
//all buttons
    private JButton brownies;
    //private JButton drinks;
    private JButton toppings;
    private JButton fries;
    private JButton marinera;
    private JButton bluecheese;
    private JButton clear;
    private JButton main;
    private JButton sides;
    private JButton drinks;


    public UIMenu(){
        //main screen
        //this.setLayout(new GridLayout(3,3,10,30));


        //left panel
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(0,100,150));
        leftPanel.setPreferredSize(new Dimension(100,400));


        //right panel
        JPanel rightPanel = new JPanel();
        rightPanel.setPreferredSize( new Dimension(100,400));
        rightPanel.setBackground(new Color(0,100,150));

        //center panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(3,3,10,30));
        centerPanel.setBackground(Color.ORANGE);

        //bottom panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.setPreferredSize(new Dimension(600,100));
        bottomPanel.setBackground(Color.WHITE);
        bottomPanel.add(new JLabel("Costumer:"));



//addition of the panels
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(leftPanel, BorderLayout.WEST );
        mainPanel.add(rightPanel, BorderLayout.EAST);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);


//items and all buttons
        brownies = new JButton("Brownies");
        drinks = new JButton("Drinks");
        toppings = new JButton("toppings");
        fries = new JButton("Fries");
        marinera = new JButton("Marinera");
        bluecheese = new JButton("Bluecheese");
        clear = new JButton("CLEAR");
        main = new JButton("Main");
        sides = new JButton ("Sides");
        drinks = new JButton ("Drinks");




//buttons on main panel
        centerPanel.add(brownies);
        centerPanel.add(drinks);
        centerPanel.add(toppings);
        centerPanel.add(fries);
        centerPanel.add(marinera);
        centerPanel.add(bluecheese);
        rightPanel.add(clear);
        leftPanel.add(main);
        leftPanel.add(sides);
        leftPanel.add(drinks);
        this.add(mainPanel);


    }
    //main method
    public static void main(String [] args){
        UIMenu frame = new UIMenu();
        frame.setTitle("WC Donalds ^__^");
        frame.setSize(600,400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }




}
