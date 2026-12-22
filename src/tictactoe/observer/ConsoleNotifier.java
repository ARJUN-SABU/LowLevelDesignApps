package tictactoe.observer;

public class ConsoleNotifier extends IObserver{
    public void update(String msg){
        System.out.println("[[NOTIFICATION]] " + msg);
    }
}
