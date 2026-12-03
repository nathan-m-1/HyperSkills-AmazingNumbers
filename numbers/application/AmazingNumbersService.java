package numbers.application;

import numbers.model.*;
import numbers.model.request.NumbersRequest;
import numbers.model.response.NumberResponse;
import numbers.model.response.NumbersResponse;

public class AmazingNumbersService {

    private final AmazingNumbersGame game;

    public AmazingNumbersService(AmazingNumbersGame game){
        this.game = game;
    }

    public NumberResponse amazingNumbers(long number){
        return game.amazingNumbers(number);
    }

    public NumbersResponse amazingNumbersWithRange(long number, int range){
        return game.amazingNumbersWithRange(number, range);
    }

    public NumbersResponse amazingNumbersWithRangeAndProperties(NumbersRequest request){
        return game.amazingNumbersWithRangeAndProperties(request);
    }
}
