package main;

import javax.swing.*;

public class Main {
    public static void main(String[]args){
        JFrame window=new JFrame("Chaturanga");
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //when we close the window it will close the program
        window.setResizable(false);

        //add GamePanel to this window
        GamePanel gp = new GamePanel();
        window.add(gp);
        window.pack();

        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gp.launchGame();
    }
}
