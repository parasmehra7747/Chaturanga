package piece;

import main.GamePanel;

public class Ship extends Piece{
    public Ship(int color, int col, int row){
        super(color, col, row);

        if(color== GamePanel.WHITE){
            image=getImage("/piece/ship-w");
        } else if (color== GamePanel.ORANGE) {
            image=getImage("/piece/ship-o");
        } else if (color== GamePanel.PURPLE) {
            image=getImage("/piece/ship-p");
        }else{
            image=getImage("/piece/ship-g");
        }
    }

    @Override
    public boolean canMove(int targetCol, int targetRow) {
        if(isWithinBoard(targetCol, targetRow)){
            // Check if it's not the same square
            if (targetCol == preCol && targetRow == preRow) {
                return false;
            }

            // Check if it's a diagonal move
            if(Math.abs(targetCol-preCol)==Math.abs(targetRow-preRow)){
                // Check if the square is valid (empty or valid capture)
                // AND check if there are no pieces blocking the diagonal path
                if(isValidSquare(targetCol, targetRow) && !pieceOnDiagonalLine(targetCol, targetRow)){
                    return true;
                }
            }
        }
        return false;
    }
}