package board;

import pieces.COLOR;
import pieces.None;
import pieces.Piece;

import java.util.ArrayList;
import java.util.Random;

/**
 * Ai játékos aki magától lép minden lépésre egy véletlenszerű, de korrekt lépést.
 */
public class AI extends Player{
    private ArrayList<Move> legalMoves = new ArrayList<>();
    private final Random random = new Random();

    /**
     * Ai konstruktora ,Mindig ez a fekete játékos, ha egyszemélyes módban játszunk.
     * @param board ehhez a táblához tartozik az AI.
     */
    public AI( Board board) {
        super(COLOR.BLACK, board);
        random.setSeed(System.currentTimeMillis());
    }

    /**
     * Véletlenszerűen lép egyet a generált lépések közül.
     */
    @Override
    public void step() {
        Move move = legalMoves.get(random.nextInt(legalMoves.size()));
        move.getSelectedPiece().moveTo(move.getTargetPiece().getX(), move.getTargetPiece().getY(), board);

    }
    /**
     * legenerálja az összes lehetséges lépést.
     */
    public void generateLegalMoves(){
        legalMoves.clear();
        //Generating valid moves
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Piece piece = board.getPieceAt(x, y);
                if (piece.getClass() != None.class && piece.getColor() == COLOR.BLACK) {
                    for (int targetX = 0; targetX < 8; targetX++) {
                        for (int targetY = 0; targetY < 8; targetY++) {
                            if (piece.isValid(targetX, targetY, board)) {
                                legalMoves.add(new Move(piece, board.getPieceAt(targetX, targetY)));
                            }
                        }
                    }
                }
            }
        }
    }
    /**
     * @return visszaadja a legenerált lépéseket
     */
    @Override
    public ArrayList<Move> getLegalMoves() {
        return legalMoves;
    }
    /**
     * beállítja a legenerált lépéseket.
     * @param legalMoves Erre állítja be.
     */
    @Override
    public void setLegalMoves(ArrayList<Move> legalMoves) {
        this.legalMoves = legalMoves;
    }
}
