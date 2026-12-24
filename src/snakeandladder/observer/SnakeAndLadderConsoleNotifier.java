package snakeandladder.observer;

public class SnakeAndLadderConsoleNotifier extends IObserver{
    public void update(String message){
        System.out.println("[[NOTIFICATION]]: " + message);
    }
}
