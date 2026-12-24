package snakeandladder.strategy;

import snakeandladder.model.Board;

public interface SnakeAndLadderRules {
    boolean isValidMove(int currentPos, int diceVal, int boardSize);
    int calculateNewPos(int currentPos, int diceVal, Board board);
    boolean checkWin(int currentPos, int boardSize);
}
