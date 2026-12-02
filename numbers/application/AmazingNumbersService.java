package numbers.application;

import numbers.model.*;

import java.util.List;

public class AmazingNumbersService {

    private final AmazingNumbersGame game;

    public AmazingNumbersService(AmazingNumbersGame game){
        this.game = game;
    }

    public GameResult amazingNumbers(long number){
        return game.amazingNumbers(number);
    }

    public GameResults amazingNumbersWithRange(long number, int range){
        return game.amazingNumbersWithRange(number, range);
    }

    public GameResults amazingNumbersWithRangeAndProperties(AmazingNumbersRequest request){
        return game.amazingNumbersWithRangeAndProperties(request);
    }
}
