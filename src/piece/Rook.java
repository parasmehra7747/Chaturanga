package piece;

import main.GamePanel;

public class Rook extends Piece{
    public Rook(int color, int col, int row){
        super(color, col, row);

        if(color== GamePanel.WHITE){
            image=getImage("/piece/rook-w");
        } else if (color== GamePanel.ORANGE) {
            image=getImage("/piece/rook-o");
        } else if (color== GamePanel.PURPLE) {
            image=getImage("/piece/rook-p");
        }else{
            image=getImage("/piece/rook-g");
        }
    }
    public boolean canMove(int targetCol, int targetRow) {
        if(isWithinBoard(targetCol, targetRow)){
            // Check if it's not the same square
            if (targetCol == preCol && targetRow == preRow) {
                return false;
            }

            //because rook can move either vertical or horizontal
            if(targetCol==preCol||targetRow==preRow){
                if(isValidSquare(targetCol, targetRow) && !pieceOnStraightLine(targetCol, targetRow)){
                    return true;
                }
            }
        }return false;
    }
}