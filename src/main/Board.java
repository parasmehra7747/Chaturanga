package main;

import java.awt.*;

public class Board {
    public static final int MAX_COL=8;
    public static final int MAX_ROW=8;
    public static final int SQUARE_SIZE=100; // for board size with every square having 100*100
    public static final int HALF_SQUARE_SIZE=SQUARE_SIZE/2;

    public void draw(Graphics2D g2){

        int c=0; //for coloring the squares

        for (int row=0;row<MAX_ROW;row++){
            for(int col=0;col<MAX_COL;col++){
                if (c==0){
                    g2.setColor(new Color(210,165,125)); //for color 1
                    c=1;
                }else{
                    g2.setColor(new Color(175,115,70)); //for color 2
                    c=0;
                }
                g2.fillRect(col*SQUARE_SIZE,row*SQUARE_SIZE,SQUARE_SIZE,SQUARE_SIZE);
            }
            if(c==0){
                c=1;
            }else{
                c=0;
            }
        }
        // --- Add Notation ---
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        // Font: "a bit smaller size"
        g2.setFont(new Font("Inter", Font.BOLD, 12));

        // Color: "grey color with low transperancy" (using alpha channel)
        // 128, 128, 128 is grey. 150 is about 60% opacity.
        g2.setColor(new Color(69, 69, 69, 150));

        for (int row = 0; row < MAX_ROW; row++) {
            // Draw numbers (1-8, bottom to top) on the first column (col 0)
            String number = String.valueOf(8 - row);

            // Draw text in the top-left corner of the square
            g2.drawString(number, 5, row * SQUARE_SIZE + 15);
        }

        String[] letters = {"a", "b", "c", "d", "e", "f", "g", "h"};
        // Get font metrics to calculate string width for right-alignment
        FontMetrics metrics = g2.getFontMetrics();

        for (int col = 0; col < MAX_COL; col++) {
            // Draw letters (A-H) at the "upper right corner of the lower index" (bottom row)
            String letter = letters[col];
            int stringWidth = metrics.stringWidth(letter);

            // X-pos: (col * 100) + 100 (right edge) - width - 5 (padding)
            int x = (col * SQUARE_SIZE) + SQUARE_SIZE - stringWidth - 5;
            // Y-pos: (7 * 100) (bottom row) + 15 (top padding)
            int y = (7 * SQUARE_SIZE) + 15; // "upper" part of "lower index"

            g2.drawString(letter, x, y);
        }
    }
}
