package Util;

import View.ChessBoardPanel;
import Pieces.*;
import GameLogic.Board;

import java.io.*;

/**
 * FEN (Forsyth–Edwards Notation)-ben tároljuk a játékállást.
 * Amit szerializálással mentünk fájlba.
 * A FEN itt három részből áll elválasztva szóközökel.
 *[0] -> A jelenlegi tábla játékállása sorokra osztva, / jellel elválasztva.
 *[1] -> Melyik szín következik.
 *[2] -> Melyik bástya tud még sáncolni.
 */
public class FENString implements Serializable {
    private final String fenString;

    /**
     * FENString konstruktora
     * @param board a tábla aminek állását akarjuk elmnenteni.
     */
    public FENString(Board board) {
        fenString = BoardToFEN(board);
    }

    /**
     * Másik konstruktor abban az esetben ha FEN stringből akarnánk táblát létrehozni.
     * @param s a FEN string.
     */
    public FENString(String s) {
        fenString = s;
    }

    /**
     * Szerializálva elmenti a FENStringet fájlba.
     * @param filename a fájl ahova mentünk.
     */
    public void save(String filename) {
        File saveFile = new File(filename);
        if(!saveFile.exists()) {
            try {
                saveFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        ObjectOutputStream outputStream ;
        try {
            outputStream = new ObjectOutputStream(new FileOutputStream(saveFile));
            outputStream.writeObject(this);
            System.out.println("Object serialized successfully.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Deszerializálj a filet.
     * @param file a file amit deszerializálunk.
     * @return A kapott FENString.
     */
    public static FENString load(File file) {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(file))) {
            return (FENString) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Fenstringből játékállást képez
     * @return a kapott játékállás
     */
    public Board FENToBoard (){
        /*[0] -> Board.Board Standing -> split by / rank[8]
        [1] -> Color to move (w/b)
        [2] -> castling ability
        [3] -> en passant availability
        [4] -> halfmoves
        */
        Piece[][] squares = new Piece[8][8];
        int y = 0;
        String[] fields = fenString.split(" ");
        String[] ranks = fields[0].split("/");
        //[0]
        for(String rank : ranks) {
            int x = 0;
            for (char c : rank.toCharArray()) {
                Piece piece;
                if(Character.isDigit(c)){    //Ha a kapott karakter n szam akkor a kovetkezo n mezo ures lesz
                    for (int i = 0; i < Character.getNumericValue(c); i++) {
                        piece = null;
                        squares[x][y] = piece;
                        ++x;
                    }
                    continue;
                }

                piece = switch (c) {
                    case 'p' -> new Pawn(Util.COLOR.BLACK);
                    case 'P' -> new Pawn(Util.COLOR.WHITE);
                    case 'b' -> new Bishop(Util.COLOR.BLACK);
                    case 'B' -> new Bishop(Util.COLOR.WHITE);
                    case 'r' -> new Rook(Util.COLOR.BLACK);
                    case 'R' -> new Rook(Util.COLOR.WHITE);
                    case 'n' -> new Knight(Util.COLOR.BLACK);
                    case 'N' -> new Knight(Util.COLOR.WHITE);
                    case 'q' -> new Queen(Util.COLOR.BLACK);
                    case 'Q' -> new Queen(Util.COLOR.WHITE);
                    case 'k' -> new King(Util.COLOR.BLACK);
                    case 'K' -> new King(Util.COLOR.WHITE);
                    default -> null;
                };
                squares[x][y] = piece;
                x++;
            }
            y++;
        }
        //[2]
        for (char rook : fields[2].toCharArray()) {
            Rook piece = getRook(rook, squares);

            if (piece != null) {
                piece.setCastle(true);
            }
        }
        Board board = new Board(squares);
        //[1]
        board.setCurrentPlayer((fields[1].equals("w"))? Util.COLOR.WHITE : Util.COLOR.BLACK);
        return board;
    }

    /**
     * segéfüggvény a FENToBoardnak
     * @param rook egy char ami szimbolizálj a keresett bástyát.
     * @param squares a bábuk állása.
     * @return a megtalált bástya.
     */
    private Rook getRook(char rook, Piece[][] squares) {
        Rook piece = null;
        switch(rook) {
            case 'K' -> {
                if (squares[7][7].getClass() == Rook.class && squares[7][7].getColor()== Util.COLOR.WHITE) {piece = (Rook) squares[7][7];}
            }
            case 'k' -> {
                if (squares[7][0].getClass() == Rook.class && squares[7][0].getColor()== Util.COLOR.BLACK) {piece = (Rook) squares[7][0];}
            }
            case 'Q' -> {
                if (squares[0][7].getClass() == Rook.class && squares[0][7].getColor()== Util.COLOR.WHITE) {piece = (Rook) squares[0][7];}
            }
            case 'q' -> {
                if (squares[0][0].getClass() == Rook.class && squares[0][0].getColor()== Util.COLOR.BLACK) {piece = (Rook) squares[0][0];}
            }
            default -> {}
        }
        return piece;
    }

    /**
     * Játékállásból Fenstringet képez.
     * @param board a jelenlegi játékállás.
     * @return A fenstring stringje.
     */
    public String BoardToFEN(Board board) {
         /*[0] -> Board.Board Standing -> split by / rank[8]
        [1] -> Color to move (w/b)
        [2] -> castling ability
        [3] -> en passant availability
        [4] -> halfmoves
        */

        StringBuilder fen = new StringBuilder();

        // [0]
        for (int y = 0; y < 8; y++) {
            int empty = 0;
            for (int x = 0; x < 8; x++) {

                String c = getPieceCode(board.getPieceAt(x, y));

                if (c == null){
                    empty++;
                }

                if(c != null || x==7){
                    if(empty != 0){
                        fen.append(empty);
                        empty = 0;
                    }
                    if (c!= null) fen.append(c);
                }
            }
            if (y!= 7) fen.append("/");
        }

        // [1]
        if(ChessBoardPanel.getNextPlayer().getColor() == Util.COLOR.WHITE){
            fen.append(" w ");
        }else fen.append(" b ");

        // [2]

        // Checks the four corners and if there's a rook there which hasnt moved also check if their king can still castle
        boolean castle = false;
        for (int y = 1; y >= 0; y--) {
            for (int x = 1; x >= 0; x--) {
                Piece piece = board.getPieceAt(7*x,7*y);
                if(piece.getClass() == Rook.class && piece.getColor() == ( (y == 1)? Util.COLOR.WHITE : Util.COLOR.BLACK)){
                    Rook rook = (Rook) piece;
                    if (rook.canCastle()){
                        if (x == 1 ) fen.append((piece.getColor() == Util.COLOR.WHITE) ? "K" : "k");
                        else fen.append((piece.getColor() == Util.COLOR.WHITE) ? "Q" : "q");
                        castle = true;
                    }
                }
            }
        }
        if(!castle) fen.append("-");
        return fen.toString();
    }

    /**
     * Az adott bábúbol charactert képez
     */
    private static String getPieceCode(Piece piece) {
        return switch (piece.getClass().getSimpleName()) {
            case "None" -> null;
            case "Pawn" -> piece.getColor() == Util.COLOR.WHITE? "P" : "p";
            case "Knight" -> piece.getColor() == Util.COLOR.WHITE? "N" : "n";
            case "Bishop" -> piece.getColor() == Util.COLOR.WHITE? "B" : "b";
            case "Rook" -> piece.getColor() == Util.COLOR.WHITE? "R" : "r";
            case "Queen" -> piece.getColor() == Util.COLOR.WHITE? "Q" : "q";
            case "King" -> piece.getColor() == Util.COLOR.WHITE? "K" : "k";
            default -> throw new IllegalArgumentException("Unknown piece type: " + piece.getClass().getName());
        };
    }


}
