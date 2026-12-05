package numbers.model;

import numbers.model.enums.GameProperty;
import numbers.model.exception.InvalidPropertiesException;
import numbers.model.request.NumbersRequest;
import numbers.model.response.GameError;
import numbers.model.response.NumberResponse;
import numbers.model.response.NumbersResponse;

import java.util.*;

public class AmazingNumbersGame {

    public NumberResponse amazingNumbers(long number) {
        Optional<GameError> error = validateNaturalNumber(number);
        if(error.isPresent()){
            return error.get();
        }
        int properties = verifyProperties(number);
        return new NumberResponse.Completed(number, toGamePropertyMap(properties));
    }

    public NumbersResponse amazingNumbersWithRange(long number, int range) {
        Optional<GameError> error = validateNaturalNumber(number);
        if(error.isPresent()){
            return error.get();
        }
        int numbersWithProperty = 0;
        Map<Long, List<GameProperty>> numbersFiltered = new LinkedHashMap<>();

        while (numbersWithProperty < range) {
            int properties = verifyProperties(number);
            if (properties != 0) {
                numbersFiltered.put(number, toGamePropertyList(properties));
                numbersWithProperty++;
            }
            number++;
        }
        return new NumbersResponse.Completed(numbersFiltered);
    }

    public NumbersResponse amazingNumbersWithRangeAndProperties(NumbersRequest request) {
        Optional<GameError> error = validateNaturalNumber(request.number());
        if(error.isPresent()){
            return error.get();
        }
        var invalidProperties = GameProperty.getInvalidPairs(request.propsPresent(), request.propsNotPresent());
        if (!invalidProperties.isEmpty()) {
            throw new InvalidPropertiesException(invalidProperties);
        }

        Map<Long, List<GameProperty>> numbersFiltered = new LinkedHashMap<>();
        long number = request.number();
        while (numbersFiltered.size() < request.range()) {
            int properties = verifyProperties(number);
            boolean hasRequestedProperties = checkRequestedProperties(properties, request.propsPresent(), request.propsNotPresent());
            if (hasRequestedProperties) {
                numbersFiltered.put(number, toGamePropertyList(properties));
            }
            number++;
        }
        return new NumbersResponse.Completed(numbersFiltered);
    }

    private static boolean checkRequestedProperties(int properties, List<GameProperty> propsPresent, List<GameProperty> propsNotPresent) {
        for (GameProperty gameProp : propsPresent) {
            if ((properties & (1 << gameProp.ordinal())) == 0) {
                return false;
            }
        }
        for (GameProperty gameProp : propsNotPresent) {
            if ((properties & (1 << gameProp.ordinal())) != 0) {
                return false;
            }
        }
        return true;
    }

    private int verifyProperties(long number) {

        int properties = 0;

        if (NumberPropertyChecker.isEven(number)) {
            properties |= 1 << GameProperty.EVEN.ordinal();
        }
        if (NumberPropertyChecker.isOdd(number)) {
            properties |= 1 << GameProperty.ODD.ordinal();
        }
        if (NumberPropertyChecker.isBuzz(number)) {
            properties |= 1 << GameProperty.BUZZ.ordinal();
        }
        if (NumberPropertyChecker.isDuck(number)) {
            properties |= 1 << GameProperty.DUCK.ordinal();
        }
        if (NumberPropertyChecker.isPalindromic(number)) {
            properties |= 1 << GameProperty.PALINDROMIC.ordinal();
        }
        if (NumberPropertyChecker.isGapful(number)) {
            properties |= 1 << GameProperty.GAPFUL.ordinal();
        }
        if (NumberPropertyChecker.isSpy(number)) {
            properties |= 1 << GameProperty.SPY.ordinal();
        }
        if (NumberPropertyChecker.isSquare(number)) {
            properties |= 1 << GameProperty.SQUARE.ordinal();
        }
        if (NumberPropertyChecker.isSunny(number)) {
            properties |= 1 << GameProperty.SUNNY.ordinal();
        }
        if (NumberPropertyChecker.isJumping(number)) {
            properties |= 1 << GameProperty.JUMPING.ordinal();
        }
        if (NumberPropertyChecker.isHappy(number)) {
            properties |= 1 << GameProperty.HAPPY.ordinal();
        }
        if (NumberPropertyChecker.isSad(number)) {
            properties |= 1 << GameProperty.SAD.ordinal();
        }
        return properties;
    }

    private List<GameProperty> toGamePropertyList(int properties) {
        List<GameProperty> gameProperties = new ArrayList<>();
        for (GameProperty prop : GameProperty.values()) {
            if ((properties & (1 << prop.ordinal())) != 0) {
                gameProperties.add(prop);
            }
        }
        return gameProperties;
    }

    private Map<GameProperty, Boolean> toGamePropertyMap(int properties) {
        Map<GameProperty, Boolean> propsMap = new HashMap<>();
        for (GameProperty prop : GameProperty.values()) {
            if ((properties & (1 << prop.ordinal())) != 0) {
                propsMap.put(prop, true);
            } else {
                propsMap.put(prop, false);
            }
        }
        return propsMap;
    }

    private Optional<GameError> validateNaturalNumber(long number) {
        if (number <= 0) {
            return Optional.of(new GameError.NotNaturalNumber(number));
        }
        return Optional.empty();
    }
}
