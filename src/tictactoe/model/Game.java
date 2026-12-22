package tictactoe.model;

import tictactoe.observer.IObserver;
import tictactoe.strategy.Rule;
import tictactoe.strategy.StandardRule;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

public class Game {
    Board board;
    Deque<Player> players;
    Rule rule;
    List<IObserver> observers;
    boolean gameOver;

    public Game(int boardSize){
        board = new Board(boardSize);
        rule = new StandardRule();
        gameOver = false;
        this.players = new LinkedList<>();
        this.observers = new LinkedList<>();
    }

    public void addPlayer(Player player){
        this.players.addLast(player);
    }

    public void addObserver(IObserver observer){
        this.observers.add(observer);
    }

    public void notify(String msg){
        for(IObserver observer : observers){
            observer.update(msg);
        }
    }

    public void setRule(Rule rule){
        this.rule = rule;
    }

    public void play() {
        if(players.size() < 2) {
            System.out.println("Need at least 2 players!");
            return;
        }

        notify("Tic Tac Toe Game Started!");

        Scanner scanner = new Scanner(System.in);

        while(!gameOver) {
            board.display();

            // Take out the current player from dequeue
            Player currentPlayer = players.peekFirst();
            System.out.print(currentPlayer.getName() + " (" + currentPlayer.getSymbol().getMark() + ") - Enter row and column: ");

            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // check if move is valid
            if(rule.isValidMove(board, row, col)) {
                board.placeMark(row, col, currentPlayer.getSymbol());
                notify(currentPlayer.getName() + " played (" + row + "," + col + ")");

                if(rule.checkWinCondition(board, currentPlayer.getSymbol())) {
                    board.display();
                    System.out.println(currentPlayer.getName() + " wins!");
                    currentPlayer.incrementScore();

                    notify(currentPlayer.getName() + " wins!");

                    gameOver = true;
                }
                else if(rule.checkDrawCondition(board)) {
                    board.display();

                    System.out.println("It's a draw!");
                    notify("Game is Draw!");

                    gameOver = true;
                }
                else {
                    // Move player to back of queue
                    players.removeFirst();
                    players.addLast(currentPlayer);
                }
            }
            else {
                System.out.println("Invalid move! Try again.");
            }
        }
    }
}
