package piece;

import main.GamePanel;

public class Knight extends Piece{
    public Knight(int color, int col, int row){
        super(color, col, row);

        if(color== GamePanel.WHITE){
            image=getImage("/piece/knight-w");
        } else if (color== GamePanel.ORANGE) {
            image=getImage("/piece/knight-o");
        } else if (color== GamePanel.PURPLE) {
            image=getImage("/piece/knight-p");
        }else{
            image=getImage("/piece/knight-g");
        }
    }
    public boolean canMove(int targetCol, int targetRow) {
        if(isWithinBoard(targetCol, targetRow)){
            if(Math.abs(targetCol-preCol)*Math.abs(targetRow-preRow)==2){
                if(isValidSquare(targetCol, targetRow)){
                    return true;
                }
            }
        }return false;
    }
}
