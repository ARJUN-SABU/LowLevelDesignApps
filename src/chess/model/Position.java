package chess.model;

public class Position {
    private int row;
    private int col;

    public Position(){
        row = 0;
        col = 0;
    }

    public Position(int row, int col){
        this.row = row;
        this.col = col;
    }

    public int getRow(){
        return row;
    }

    public int getCol(){
        return col;
    }

    public boolean isValid(){
        return row >= 0 && row < 8 && col >= 0 && col < 8;
    }

    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null) return false;
        Position other = (Position)obj;
        return this.row == other.row && this.col == other.col;
    }

    public String toString(){
        return "(" + row + "," + col + ")";
    }

    public String toChessNotation(){
        char file = (char)('a' + col);
        int rank = 8 - row;
        return "" + file + "" + rank;
    }
}
