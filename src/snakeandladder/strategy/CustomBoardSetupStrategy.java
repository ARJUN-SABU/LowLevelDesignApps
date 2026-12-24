package snakeandladder.strategy;

import snakeandladder.model.Board;
import snakeandladder.model.Ladder;
import snakeandladder.model.Snake;

import java.util.ArrayList;
import java.util.List;

public class CustomBoardSetupStrategy extends BoardSetupStrategy{

    private int numSnakes;
    private int numLadders;
    private boolean random;
    private List<Pair> snakes;
    private List<Pair> ladders;

    private class Pair{
        int start;
        int end;
        Pair(int start, int end){
            this.start = start;
            this.end = end;
        }
    }

    public CustomBoardSetupStrategy(int numSnakes, int numLadders, boolean random){
        this.numSnakes = numSnakes;
        this.numLadders = numLadders;
        this.random = random;
        snakes = new ArrayList<>();
        ladders = new ArrayList<>();
    }

    public void addSnake(int start, int end){
        snakes.add(new Pair(start, end));
    }
    public void addLadder(int start, int end){
        ladders.add(new Pair(start, end));
    }

    public void setupBoard(Board board){
        int size = board.getBoardSize();

        if(random){
            int count = 0;
            while(count < numSnakes){
                int start = (int)(Math.random() * size);
                int end = (int)(Math.random() * start);
                if(board.canAddEntity(start)){
                    board.addBoardEntity(new Snake(start, end));
                }
                count++;
            }
            count = 0;
            while(count < numLadders){
                int start = (int)(Math.random()*size);
                int end = (int)(Math.random()*(size-start)) + 1 + start;
                if(board.canAddEntity(start)){
                    board.addBoardEntity(new Ladder(start, end));
                }
                count++;
            }
        }else{
            for(Pair pair : snakes){
                if(board.canAddEntity(pair.start)){
                    board.addBoardEntity(new Snake(pair.start, pair.end));
                }
            }

            for(Pair pair: ladders){
                if(board.canAddEntity(pair.start)){
                    board.addBoardEntity(new Ladder(pair.start, pair.end));
                }
            }
        }
    }
}
