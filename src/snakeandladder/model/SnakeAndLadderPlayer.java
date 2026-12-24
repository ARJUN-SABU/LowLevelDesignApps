package snakeandladder.model;

public class SnakeAndLadderPlayer {
    private int id;
    private String name;
    private int position;
    private int score;

    public SnakeAndLadderPlayer(int id, String name){
        this.id = id;
        this.name = name;
        this.position = 0;
        this.score = 0;
    }

    public String getName(){
        return name;
    }

    public int getPosition(){
        return position;
    }

    public void setPosition(int position){
        this.position = position;
    }

    public int getScore(){
        return score;
    }

    public void incrementScore(){
        score++;
    }
}
