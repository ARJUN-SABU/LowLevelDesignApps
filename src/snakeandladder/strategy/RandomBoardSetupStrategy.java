package snakeandladder.strategy;

import snakeandladder.enums.Difficulty;
import snakeandladder.model.Board;
import snakeandladder.model.Ladder;
import snakeandladder.model.Snake;

public class RandomBoardSetupStrategy extends BoardSetupStrategy{

    private Difficulty difficulty;

    public RandomBoardSetupStrategy(Difficulty difficulty){
        this.difficulty = difficulty;
    }

    private void setupWithProbability(Board board, double snakeProbability){
        // 10% of the boards let's say would be snakes and ladders.
        int size = board.getBoardSize();
        int totalEntities = (int)(size * 0.1);

        // Create each entity, i.e, create each snake and(or) ladder
        // now basis the snakeProbability.
        for(int i = 0; i<totalEntities; i++){
            // Gives a random number >= 0.0 and < 1
            double prob = Math.random();

            // say the user choose Difficulty === EASY. So the snakeProbability given to
            // us will be 0.3.
            // Now from 0.0 to 0.3 there are lesser numbers compared to 0.4 to 1 range.
            // So there are lesser chances that the prob number generated now will be
            // between 0.0 to 0.3 range and more changes it will be in the range 0.4 to 1.
            // So that means, we would end up making more ladders than the snakes and thus
            // the user would be easy be able to reach the last cell of the board via ladders.
            // So if prob < snakeProbability => number is in the range 0.0 to snakeProbability.
            // So build a snake in the board. Otherwise build a ladder.
            if(prob < snakeProbability){
                int attempts = 0;
                while(attempts < 50){
                    int start = (int)(Math.random()*size);
                    int end = (int)(Math.random()*start);
                    if(board.canAddEntity(start)){
                        board.addBoardEntity(new Snake(start, end));
                        break;
                    }
                    attempts++;
                }
            }else{
                int attempts = 0;
                while(attempts < 50){
                    int start = (int)(Math.random()*size);
                    int end = (int)(Math.random()*(size - start)) + 1 + start;
                    if(board.canAddEntity(start) && end <= size){
                        board.addBoardEntity(new Ladder(start, end));
                        break;
                    }
                    attempts++;
                }
            }
        }
    }

    public void setupBoard(Board board){
        switch(difficulty){
            case Difficulty.EASY:
                setupWithProbability(board, 0.3); // 30% snakes and 70% ladders
                break;
            case Difficulty.MEDIUM:
                setupWithProbability(board, 0.5); // 50% snakes and 50% ladders
                break;
            case Difficulty.HARD:
            default:
                setupWithProbability(board, 0.7); // 70% snakes and 50% ladders
                break;
        }
    }
}
