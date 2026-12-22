package tictactoe;

import tictactoe.enums.GameType;
import tictactoe.model.Game;
import tictactoe.model.GameFactory;
import tictactoe.model.Player;
import tictactoe.model.Symbol;
import tictactoe.observer.ConsoleNotifier;
import tictactoe.observer.IObserver;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        System.out.println("=== TIC TAC TOE GAME ===");

        // Create game with custom board size
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter board size (e.g., 3 for 3x3): ");
        int boardSize = scanner.nextInt();

        Game game = GameFactory.createGame(GameType.STANDARD, boardSize);

        // Add observer
        IObserver notifier = new ConsoleNotifier();
        game.addObserver(notifier);

        // Create players with custom symbols
        Player player1 = new Player(1, "Arjun", new Symbol('X'));
        Player player2 = new Player(2, "Sabu", new Symbol('O'));

        game.addPlayer(player1);
        game.addPlayer(player2);

        // Play the game
        game.play();
    }
}
