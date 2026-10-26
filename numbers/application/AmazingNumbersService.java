package numbers.application;

import numbers.model.AmazingNumbersGame;
import numbers.model.GameResult;

public class AmazingNumbersService {

    private final AmazingNumbersGame game;

    public AmazingNumbersService(AmazingNumbersGame game){
        this.game = game;
    }

    public boolean isEven(long number){
        return game.isEven(number);
    }

    public boolean isDivisibleBySeven(long number){
        return game.isDivisibleBySeven(number);
    }

    public boolean endsWithSeven(long number){
        return game.endsWithSeven(number);
    }

    public boolean isDuckNumber(long number){
        return game.isDuckNumber(number);
    }

    public boolean isPalindromic(long number){
        return game.isPalindromic(number);
    }

    public GameResult revealAmazingNumbers(long number){
        return game.revealAmazingNumbers(number);
    }
}
