package piece;

import main.GamePanel;

public class King extends Piece{
    public King(int color, int col, int row){
        super(color, col, row);

        if(color== GamePanel.WHITE){
            image=getImage("/piece/king-w");
        } else if (color== GamePanel.ORANGE) {
            image=getImage("/piece/king-o");
        } else if (color== GamePanel.PURPLE) {
            image=getImage("/piece/king-p");
        }else{
            image=getImage("/piece/king-g");

        }
    }
    public boolean canMove(int targetCol, int targetRow){
        if(isWithinBoard(targetCol,targetRow)){
            if(Math.abs(targetCol - preCol)+ Math.abs(targetRow - preRow) == 1 ||
                Math.abs(targetCol - preCol)*Math.abs(targetRow - preRow)==1){
                if(isValidSquare(targetCol,targetRow)){
                    return true;
                }
            }
        }
        return false;
    }
}
