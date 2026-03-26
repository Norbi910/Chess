package tests;

import GameLogic.AI;
import View.ChessBoardPanel;
import Util.FENString;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class AITest {
    AI ai;
    ChessBoardPanel chessBoardPanel;

    @BeforeEach
    void setUp(){
       chessBoardPanel = new ChessBoardPanel(true, new FENString("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq"));
       ai = (AI) ChessBoardPanel.playerBlack;
    }
    @Test
    void testLegalMoveGeneration(){
        //Since we are in starting position there are 20 legal openings according to both my calculations (and wikipedia)
        ai.generateLegalMoves();
        ai.setLegalMoves(chessBoardPanel.filterLegalMoves(ai.getLegalMoves()));
        assertEquals(20, ai.getLegalMoves().size());
    }

}
