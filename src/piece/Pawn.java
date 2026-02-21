package piece;

import main.GamePanel;

public class Pawn extends Piece{
    public Pawn(int color, int col, int row){
        super(color, col, row);

        if(color== GamePanel.WHITE){
            image=getImage("/piece/pawn-w");
        } else if (color== GamePanel.ORANGE) {
            image=getImage("/piece/pawn-o");
        } else if (color== GamePanel.PURPLE) {
            image=getImage("/piece/pawn-p");
        }else{
            image=getImage("/piece/pawn-g");
        }
    }
    @Override
    public boolean canMove(int targetCol, int targetRow) {
        if (!isWithinBoard(targetCol, targetRow)) {
            return false;
        }

        // Use isValidSquare to check the target and set hittingP correctly.
        // This is the same pattern Rook, Ship, etc., use.
        boolean isTargetValid = isValidSquare(targetCol, targetRow);

        switch (color) {
            case GamePanel.WHITE: // Moves "up" (row decreases)
                // 1. Standard move (forward 1 to an empty square)
                // hittingP == null is set by isValidSquare if the square is empty.
                if (targetCol == preCol && targetRow == preRow - 1 && hittingP == null) {
                    return true;
                }
                // 2. Capture move (diagonal 1)
                // isTargetValid will be true if hittingP is an enemy piece.
                if (targetRow == preRow - 1 && Math.abs(targetCol - preCol) == 1 && isTargetValid && hittingP != null) {
                    return true;
                }
                break;
            case GamePanel.GREEN: // Moves "down" (row increases)
                // 1. Standard move (forward 1 to an empty square)
                if (targetCol == preCol && targetRow == preRow + 1 && hittingP == null) {
                    return true;
                }
                // 2. Capture move (diagonal 1)
                if (targetRow == preRow + 1 && Math.abs(targetCol - preCol) == 1 && isTargetValid && hittingP != null) {
                    return true;
                }
                break;
            case GamePanel.ORANGE: // Moves "right" (col increases)
                // 1. Standard move (forward 1 to an empty square)
                if (targetRow == preRow && targetCol == preCol + 1 && hittingP == null) {
                    return true;
                }
                // 2. Capture move (diagonal 1)
                if (targetCol == preCol + 1 && Math.abs(targetRow - preRow) == 1 && isTargetValid && hittingP != null) {
                    return true;
                }
                break;
            case GamePanel.PURPLE: // Moves "left" (col decreases)
                // 1. Standard move (forward 1 to an empty square)
                if (targetRow == preRow && targetCol == preCol - 1 && hittingP == null) {
                    return true;
                }
                // 2. Capture move (diagonal 1)
                if (targetCol == preCol - 1 && Math.abs(targetRow - preRow) == 1 && isTargetValid && hittingP != null) {
                    return true;
                }
                break;
        }

        // No need to reset hittingP; isValidSquare already handled it.
        return false;
    }
}