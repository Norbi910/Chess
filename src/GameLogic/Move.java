package GameLogic;

import Pieces.Piece;

/**
 * segédOsztály a lépések tárolásához.
 * Eltárolja a léptetni kívánt bábut és a célpontját.
 */
public class Move {
    private final Piece selectedPiece;
    private final Piece targetPiece;

    /**
     * Move konstruktora
     * @param selectedPiece Léptetni kívánt bábu.
     * @param targetPiece Célpont.
     */
    public Move(Piece selectedPiece, Piece targetPiece){
        this.selectedPiece = selectedPiece;
        this.targetPiece = targetPiece;
    }

    /**
     * @return visszaadja a léptetni kívánt bábut.
     */
    public Piece getSelectedPiece() {
        return selectedPiece;
    }

    /**
     * @return visszaadja a célpontot.
     */
    public Piece getTargetPiece() {
        return targetPiece;
    }
}
