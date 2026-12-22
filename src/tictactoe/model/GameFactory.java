package tictactoe.model;

import tictactoe.enums.GameType;
import tictactoe.strategy.StandardRule;

public class GameFactory {
    public static Game createGame(GameType type, int boardSize){
        Game game = new Game(boardSize);
        if(type == GameType.STANDARD){
            game.setRule(new StandardRule());
        }
        return game;
    }
}
