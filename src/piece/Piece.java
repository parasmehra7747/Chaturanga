package piece;

import main.Board;
import main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
//import java.time.Year;
import java.util.Objects;

//this is a super class for all pieces
public class Piece {
    public BufferedImage image;
    public int x,y;
    public int col, row, preCol, preRow;
    public int color;
    public Piece hittingP;

    //creating a constructor
    public Piece(int color, int col, int row){
        this.color=color;
        this.col=col;
        this.row=row;
        x=getX(col);
        y=getY(row);
        preCol=col;
        preRow=row;
    }

    public BufferedImage getImage(String imagePath) {
        BufferedImage image=null;

        try{
            image= ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream(imagePath + ".png")));
        } catch(IOException e) {
            e.printStackTrace();
        }
        return image;
    }

    public int getX(int col){
        return col* Board.SQUARE_SIZE;
    }

    public int getY(int row) {
        return row*Board.SQUARE_SIZE;
    }
    public int getCol(int x){
        return(x+Board.HALF_SQUARE_SIZE)/Board.SQUARE_SIZE;
    }
    public int getRow(int y){
        return(y+Board.HALF_SQUARE_SIZE)/Board.SQUARE_SIZE;
    }
    public int getIndex(){
        for(int index=0;index<GamePanel.simPieces.size();index++){
            if(GamePanel.simPieces.get(index)==this){
                return index;
            }
        }return 0;
    }
    public void updatePosition(){
        x=getX(col);
        y=getY(row);
        preCol=getCol(x);
        preRow=getRow(y);
    }
    public void resetPosition(){
        col=preCol;
        row=preRow;
        x=getX(col);
        y=getY(row);
    }
    public boolean canMove(int targetCol,int targetRow){
        return false;
    }
    public boolean isWithinBoard(int targetCol, int targetRow){
        if(targetCol>=0 && targetCol<=7 && targetRow>=0 && targetRow<=7){
            return true;
        }return false;
    }
    public Piece getHittingP(int targetCol, int targetRow){
        for(Piece piece : GamePanel.simPieces){
            if(piece.col == targetCol && piece.row == targetRow && piece!= this) {
                return piece;
            }
        }return null;
    }
    public boolean isValidSquare(int targetCol, int targetRow){
        hittingP=getHittingP(targetCol,targetRow);

        if(hittingP==null){
            return true;//if the square is not occupied
        }else{//if the square is occupied
            if(hittingP.color != this.color){
                return true;
            }else{
                hittingP=null;
            }
        }
        return false;
    }
    public boolean pieceOnStraightLine(int targetCol, int targetRow) {

        // Check vertical movement (column is the same)
        if (targetCol == preCol) {
            // Moving Up
            if (targetRow < preRow) {
                for (int r = preRow - 1; r > targetRow; r--) {
                    if (getHittingP(preCol, r) != null) {
                        return true; // Found a blocking piece
                    }
                }
            }
            // Moving Down
            else if (targetRow > preRow) {
                // Fixed loop condition: was r > targetRow, now r < targetRow
                for (int r = preRow + 1; r < targetRow; r++) {
                    if (getHittingP(preCol, r) != null) {
                        return true; // Found a blocking piece
                    }
                }
            }
        }
        // Check horizontal movement (row is the same)
        else if (targetRow == preRow) {
            // Moving Left
            if (targetCol < preCol) {
                for (int c = preCol - 1; c > targetCol; c--) {
                    if (getHittingP(c, preRow) != null) {
                        return true; // Found a blocking piece
                    }
                }
            }
            // Moving Right
            else if (targetCol > preCol) {
                for (int c = preCol + 1; c < targetCol; c++) {
                    if (getHittingP(c, preRow) != null) {
                        return true; // Found a blocking piece
                    }
                }
            }
        }

        return false; // No piece found in the way
    }
    public boolean pieceOnDiagonalLine(int targetCol, int targetRow) {
        // Check up-right
        if (targetCol > preCol && targetRow < preRow) {
            for (int c = preCol + 1, r = preRow - 1; c < targetCol && r > targetRow; c++, r--) {
                if (getHittingP(c, r) != null) {
                    return true;
                }
            }
        }
        // Check up-left
        if (targetCol < preCol && targetRow < preRow) {
            for (int c = preCol - 1, r = preRow - 1; c > targetCol && r > targetRow; c--, r--) {
                if (getHittingP(c, r) != null) {
                    return true;
                }
            }
        }
        // Check down-left
        if (targetCol < preCol && targetRow > preRow) {
            for (int c = preCol - 1, r = preRow + 1; c > targetCol && r < targetRow; c--, r++) {
                if (getHittingP(c, r) != null) {
                    return true;
                }
            }
        }
        // Check down-right
        if (targetCol > preCol && targetRow > preRow) {
            for (int c = preCol + 1, r = preRow + 1; c < targetCol && r < targetRow; c++, r++) {
                if (getHittingP(c, r) != null) {
                    return true;
                }
            }
        }
        return false;
    }
    public void draw(Graphics2D g2){
        g2.drawImage(image,x,y, Board.SQUARE_SIZE,Board.SQUARE_SIZE,null);
    }
}
