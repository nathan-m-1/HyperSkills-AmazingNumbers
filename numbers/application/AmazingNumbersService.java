package numbers.application;

import numbers.model.AmazingNumbersGame;

public class AmazingNumbersService {

    private final AmazingNumbersGame game;

    public AmazingNumbersService(AmazingNumbersGame game){
        this.game = game;
    }

    boolean isDivisibleBySeven(int number){
        return game.isDivisibleBySeven(number);
    }

    boolean endsWithSeven(int number){
        return  game.endsWithSeven(number);
    }
}
