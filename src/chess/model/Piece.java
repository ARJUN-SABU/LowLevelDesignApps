package chess.model;

import chess.enums.Color;
import chess.enums.PieceType;

import java.util.List;

public abstract class Piece {
    protected Color color;
    protected PieceType type;
    protected boolean hasMoved;

    public Piece(Color color, PieceType type){
        this.color = color;
        this.type = type;
    }

    public Color getColor(){
        return color;
    }

    public PieceType getType(){
        return type;
    }

    public boolean getHasMove(){
        return hasMoved;
    }

    public void setMoved(boolean hasMoved){
        this.hasMoved = hasMoved;
    }

    public abstract List<Position> getPossibleMoves(Position currentPos, Board board);

    public abstract String getSymbol();

    public String toString(){
        String colorStr = color == Color.WHITE ? "W" : "B";
        return colorStr + getSymbol();
    }
}
