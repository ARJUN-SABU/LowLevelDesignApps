package snakeandladder.model;

public class Ladder extends BoardEntity{
    public Ladder(int start, int end){
        super(start, end);
        if(end <= start){
            System.out.println("Invalid Ladder! End must be > Start");
        }
    }

    public void display(){
        System.out.println("Ladder: " + startPosition + " -> " + endPosition);
    }

    public String name(){
        return "LADDER";
    }
}