package numbers.application;

import numbers.model.AmazingNumbersGame;
import numbers.model.GameProperty;
import numbers.model.GameResult;
import numbers.model.GameResults;

import java.util.List;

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

    public GameResult amazingNumbers(long number){
        return game.amazingNumbers(number);
    }

    public GameResults amazingNumbersWithRange(long number, int range){
        return game.amazingNumbersWithRange(number, range);
    }

    public GameResults amazingNumbersWithRangeAndProperties(long number, int range,  List<GameProperty> propFilter){
        return game.amazingNumbersWithRangeAndProperties(number, range, propFilter);
    }
}
