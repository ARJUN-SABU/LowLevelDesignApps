package chess.model;

public class Move {
    private Position from;
    private Position to;
    private Piece piece;
    private Piece capturedPiece;

    public Move(){
    }

    public Move(Position from, Position to, Piece piece, Piece capturedPiece){
        this.from = from;
        this.to = to;
        this.piece = piece;
        this.capturedPiece = capturedPiece;
    }

    public Position getFrom(){
        return from;
    }

    public Position getTo(){
        return to;
    }

    public Piece getPiece(){
        return piece;
    }

    public Piece getCapturedPiece(){
        return capturedPiece;
    }
}
