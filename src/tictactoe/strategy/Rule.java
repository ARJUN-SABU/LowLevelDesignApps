package tictactoe.strategy;

import tictactoe.model.Board;
import tictactoe.model.Symbol;

public abstract class Rule {
    public abstract boolean isValidMove(Board board, int row, int col);
    public abstract boolean checkWinCondition(Board board, Symbol symbol);
    public abstract boolean checkDrawCondition(Board board);
}
