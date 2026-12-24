package snakeandladder.strategy;

import snakeandladder.model.Board;
import snakeandladder.model.BoardEntity;

public class StandardSnakeAndLadderRules implements SnakeAndLadderRules{
    public boolean isValidMove(int currentPos, int diceVal, int boardSize){
        return currentPos + diceVal <= boardSize;
    }
    public int calculateNewPos(int currentPos, int diceVal, Board board){
        int newPos = currentPos + diceVal;
        BoardEntity entity = board.getEntity(newPos);
        if(entity != null){
            newPos = entity.getEnd();
        }
        return newPos;
    }
    public boolean checkWin(int currentPos, int boardSize){
        return currentPos == boardSize;
    }
}
