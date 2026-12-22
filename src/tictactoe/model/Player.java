package tictactoe.model;

public class Player {
    private int playerId;
    private String name;
    private Symbol symbol;
    int score;

    public Player(int playerId, String name, Symbol symbol){
        this.playerId = playerId;
        this.name = name;
        this.symbol = symbol;
        this.score = 0;
    }

    public String getName(){
        return this.name;
    }

    public Symbol getSymbol(){
        return this.symbol;
    }

    public int getScore(){
        return this.score;
    }

    public void incrementScore(){
        this.score++;
    }
}
