package tictactoe.strategy;

import tictactoe.model.Board;
import tictactoe.model.Symbol;

public class StandardRule extends Rule{
    public boolean isValidMove(Board board, int row, int col){
        return board.isCellEmpty(row,col);
    }
    public boolean checkWinCondition(Board board, Symbol symbol){
        int size = board.getSize();
        boolean win = false;
        // check row
        for(int i = 0; i<size; i++){
            win = true;
            for(int j =0; j<size; j++){
                if(board.getCell(i, j).getMark() != symbol.getMark()){
                    win = false;
                    break;
                }
            }
            if(win) return true;
        }

        // check column
        for(int j = 0; j<size; j++){
            win = true;
            for(int i =0; i<size; i++){
                if(board.getCell(i, j).getMark() != symbol.getMark()){
                    win = false;
                    break;
                }
            }
            if(win) return true;
        }

        // check main diagonal
        win = true;
        for(int i =0; i<size; i++){
            if(board.getCell(i, i).getMark() != symbol.getMark()){
                win = false;
                break;
            }
        }
        if(win) return true;

        // check anti-diagonal
        win = true;
        for(int i =0; i<size; i++){
            if(board.getCell(i, size-i-1).getMark() != symbol.getMark()){
                win = false;
                break;
            }
        }

        return win;
    }
    public boolean checkDrawCondition(Board board){
        int size = board.getSize();
        for(int i = 0; i<size; i++){
            for(int j =0; j<size; j++){
                if(board.getCell(i, j) == board.getEmptyCell()){
                    return false;
                }
            }
        }
        return true;
    }
}
