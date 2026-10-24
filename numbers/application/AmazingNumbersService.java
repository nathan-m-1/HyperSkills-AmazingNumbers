package numbers.application;

import numbers.model.AmazingNumbersGame;

public class AmazingNumbersService {

    private final AmazingNumbersGame game;

    public AmazingNumbersService(AmazingNumbersGame game){
        this.game = game;
    }

    public boolean isEven(int number){
        return game.isEven(number);
    }

    public boolean isDivisibleBySeven(int number){
        return game.isDivisibleBySeven(number);
    }

    public boolean endsWithSeven(int number){
        return game.endsWithSeven(number);
    }

    public boolean isDuckNumber(int number){
        return game.isDuckNumber(number);
    }

    public boolean isPalindromic(int number){
        return game.isPalindromic(number);
    }
}
