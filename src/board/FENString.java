package board;

import pieces.*;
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
        [2] -> castling ability */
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
                        piece = new None(x,y);
                        squares[x][y] = piece;
                        ++x;
                    }
                    continue;
                }

                piece = switch (c) {
                    case 'p' -> new Pawn(x, y, COLOR.BLACK);
                    case 'P' -> new Pawn(x, y, COLOR.WHITE);
                    case 'b' -> new Bishop(x, y, COLOR.BLACK);
                    case 'B' -> new Bishop(x, y, COLOR.WHITE);
                    case 'r' -> new Rook(x, y, COLOR.BLACK);
                    case 'R' -> new Rook(x, y, COLOR.WHITE);
                    case 'n' -> new Knight(x, y, COLOR.BLACK);
                    case 'N' -> new Knight(x, y, COLOR.WHITE);
                    case 'q' -> new Queen(x, y, COLOR.BLACK);
                    case 'Q' -> new Queen(x, y, COLOR.WHITE);
                    case 'k' -> new King(x, y, COLOR.BLACK);
                    case 'K' -> new King(x, y, COLOR.WHITE);
                    default -> new None(x, y);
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
        board.setNextPlayer((fields[1].equals("w"))? COLOR.WHITE : COLOR.BLACK);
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
                if (squares[7][7].getClass() == Rook.class && squares[7][7].getColor()== COLOR.WHITE) {piece = (Rook) squares[7][7];}
            }
            case 'k' -> {
                if (squares[7][0].getClass() == Rook.class && squares[7][0].getColor()==COLOR.BLACK) {piece = (Rook) squares[7][0];}
            }
            case 'Q' -> {
                if (squares[0][7].getClass() == Rook.class && squares[0][7].getColor()== COLOR.WHITE) {piece = (Rook) squares[0][7];}
            }
            case 'q' -> {
                if (squares[0][0].getClass() == Rook.class && squares[0][0].getColor()==COLOR.BLACK) {piece = (Rook) squares[0][0];}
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
        StringBuilder fen = new StringBuilder();
        for (int y = 0; y < 8; y++) {
            int empty = 0;
            for (int x = 0; x < 8; x++) {
                Piece piece = board.getPieceAt(x, y);
                String c = getC(piece);
                if (c == null){
                    empty++;
                }
                if(c != null || x==7){
                    if(empty != 0){
                        fen.append(empty);
                        empty = 0;
                    }if (c!= null) fen.append(c);
                }
            }
            if (y!= 7) fen.append("/");
        }

        if(ChessBoardPanel.getNextPlayer().getColor() == COLOR.WHITE){
            fen.append(" w ");
        }else fen.append(" b ");

        boolean castle = false;
        for (int y = 1; y >= 0; y--) {
            for (int x = 1; x >= 0; x--) {
                Piece piece = board.getPieceAt(7*x,7*y);
                if(piece.getClass() == Rook.class && piece.getColor() == ( (y == 1)? COLOR.WHITE : COLOR.BLACK)){
                    Rook rook = (Rook) piece;
                    if (rook.canCastle()){
                        if (x == 1 ) fen.append((piece.getColor() == COLOR.WHITE) ? "K" : "k");
                        else fen.append((piece.getColor() == COLOR.WHITE) ? "Q" : "q");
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
    private static String getC(Piece piece) {
        String c = switch (piece.getClass().getSimpleName()) {
            case "None" -> null;
            case "Pawn" -> piece.getColor() == COLOR.WHITE? "P" : "p";
            case "Knight" -> piece.getColor() == COLOR.WHITE? "N" : "n";
            case "Bishop" -> piece.getColor() == COLOR.WHITE? "B" : "b";
            case "Rook" -> piece.getColor() == COLOR.WHITE? "R" : "r";
            case "Queen" -> piece.getColor() == COLOR.WHITE? "Q" : "q";
            case "King" -> piece.getColor() == COLOR.WHITE? "K" : "k";
            default -> throw new IllegalArgumentException("Unknown piece type: " + piece.getClass().getName());
        };
        return c;
    }


}
