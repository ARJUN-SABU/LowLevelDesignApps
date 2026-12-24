package snakeandladder.model;

public class Snake extends BoardEntity{
    public Snake(int start, int end){
        super(start, end);
        if(end >= start){
            System.out.println("Invalid Snake! End must be < Start");
        }
    }

    public void display(){
        System.out.println("Snake: " + startPosition + " -> " + endPosition);
    }

    public String name(){
        return "SNAKE";
    }
}
