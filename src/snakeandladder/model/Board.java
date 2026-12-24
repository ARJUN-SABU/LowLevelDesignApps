package snakeandladder.model;

import snakeandladder.strategy.BoardSetupStrategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Board {
    int size;
    List<BoardEntity> snakesAndLadders;
    Map<Integer, BoardEntity> boardEntities;

    public Board(int size){
        this.size = size;
        snakesAndLadders = new ArrayList<>();
        boardEntities = new HashMap<>();
    }

    public boolean canAddEntity(int position){
        return !boardEntities.containsKey(position);
    }

    public void addBoardEntity(BoardEntity entity){
        if(canAddEntity(entity.getStart())){
            snakesAndLadders.add(entity);
            boardEntities.put(entity.getStart(), entity);
        }
    }

    public void setupBoard(BoardSetupStrategy strategy){
        strategy.setupBoard(this);
    }

    public BoardEntity getEntity(int position){
        if(boardEntities.containsKey(position)){
            return boardEntities.get(position);
        }
        return null;
    }

    public int getBoardSize(){
        return size;
    }

    public void display(){
        System.out.println("\n=== Board Configuration ===");
        System.out.println("Board Size: " + size + " cells");

        int snakeCount = 0;
        int ladderCount = 0;
        for(BoardEntity entity : snakesAndLadders) {
            if(entity.name().equals("SNAKE")) snakeCount++;
            else ladderCount++;
        }

        System.out.println("\nSnakes: " + snakeCount);
        for(BoardEntity entity : snakesAndLadders) {
            if(entity.name().equals("SNAKE")) {
                entity.display();
            }
        }

        System.out.println("\nLadders: " + ladderCount);
        for(BoardEntity entity : snakesAndLadders) {
            if(entity.name().equals("LADDER")) {
                entity.display();
            }
        }
        System.out.println("=========================");
    }
}
