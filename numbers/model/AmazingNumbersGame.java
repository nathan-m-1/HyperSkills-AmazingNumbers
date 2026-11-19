package numbers.model;

import java.util.*;
import java.util.stream.Collectors;

public class AmazingNumbersGame {

    public GameResult amazingNumbers(long number){
        return new GameResult(number, verifyProperties(number));
    }

    public GameResults amazingNumbersWithRange(long number, int range){

        int numbersWithProperty = 0;
        int index = 0;
        Map<Long, List<GameProperty>> numbersFiltered = new LinkedHashMap<>();

        while(numbersWithProperty < range){
            long currentNumber = number + index;
            List<GameProperty> properties = getTrueProperties(currentNumber);
            if(!properties.isEmpty()) {
                numbersFiltered.put(currentNumber, properties);
                numbersWithProperty++;
            }
            index++;
        }

        return new GameResults(numbersFiltered);
    }

    public GameResults amazingNumbersWithRangeAndProperties(long number, int range, List<GameProperty> propFilter){

        if(GameProperty.areInvalidPairs(propFilter)){
            String nameProps = propFilter.stream()
                    .map(Enum::name)
                    .collect(Collectors.joining(", "));
            throw new InvalidPropertiesException(nameProps);
        }

        int numbersWithProperty = 0;
        int index = 0;
        Map<Long, List<GameProperty>> numbersFiltered = new LinkedHashMap<>();

        while(numbersWithProperty < range){
            long currentNumber = number + index;
            List<GameProperty> trueProperties = getTrueProperties(currentNumber);
            boolean areRequestedProperties = checkRequestedProperties(trueProperties, propFilter);
            if(areRequestedProperties) {
                numbersFiltered.put(currentNumber, trueProperties);
                numbersWithProperty++;
            }
            index++;
        }

        return new GameResults(numbersFiltered);
    }

    private static boolean checkRequestedProperties(List<GameProperty> properties, List<GameProperty> propFilter) {
        return new HashSet<>(properties).containsAll(propFilter);
    }

    public boolean isEven(long number) {
        validateNaturalNumber(number);
        return number % 2 == 0;
    }

    public boolean isOdd(long number) {
        return !isEven(number);
    }

    public boolean isDivisibleBySeven(long number) {
        validateNaturalNumber(number);
        return number % 7 == 0;
    }

    public boolean endsWithSeven(long number) {
        validateNaturalNumber(number);
        return number % 10 == 7;
    }

    public boolean isDuckNumber(long number){
        validateNaturalNumber(number);
        return String.valueOf(number).contains("0");
    }

    public boolean isPalindromic(long number){
        validateNaturalNumber(number);
        String original = String.valueOf(number);
        String reversed = new StringBuilder(original).reverse().toString();
        return original.equals(reversed);
    }

    public boolean isGapful(long number){
        validateNaturalNumber(number);
        if(number < 100){
            return false;
        }
        String numberString = String.valueOf(number);
        char firstDigit = numberString.charAt(0);
        char lastDigit = numberString.charAt(numberString.length() -1);
        int divisor = Integer.parseInt("" + firstDigit + lastDigit);
        return (number % divisor) == 0;
    }

    public boolean isSpy(long number){
        validateNaturalNumber(number);

        long sum = String.valueOf(number)
                .chars()
                .map(Character::getNumericValue)
                .sum();

        long multi = String.valueOf(number)
                .chars()
                .map(Character::getNumericValue)
                .reduce(1, (a,b) -> a * b);

        return sum == multi;
    }

    public boolean isSunny(long number){
        return isSquare(number + 1);
    }

    public boolean isSquare(long number){
        validateNaturalNumber(number);
        double sqrt = Math.sqrt(number);
        return sqrt % 1 == 0;
    }

    public boolean isBuzzNumber(long number){
        return isDivisibleBySeven(number) || endsWithSeven(number);
    }

    public boolean isJumping(long number){
        validateNaturalNumber(number);
        int[] digits = String.valueOf(number)
                .chars()
                .map(Character::getNumericValue)
                .toArray();

        for(int i = 0; i < digits.length - 1; i++){
            int first = digits[i];
            int second = digits[i + 1];
            if(Math.abs(first - second) != 1){
                return false;
            }
        }

        return true;
    }

    private void validateNaturalNumber(long number){
        if(number <= 0){
            throw new NotNaturalNumberException();
        }
    }

    private Map<GameProperty, Boolean> verifyProperties(long number) {
        Map<GameProperty, Boolean> properties = new LinkedHashMap<>();
        properties.put(GameProperty.BUZZ, isBuzzNumber(number));
        properties.put(GameProperty.DUCK, isDuckNumber(number));
        properties.put(GameProperty.PALINDROMIC, isPalindromic(number));
        properties.put(GameProperty.GAPFUL, isGapful(number));
        properties.put(GameProperty.SPY, isSpy(number));
        properties.put(GameProperty.SQUARE, isSquare(number));
        properties.put(GameProperty.SUNNY, isSunny(number));
        properties.put(GameProperty.JUMPING, isJumping(number));
        properties.put(GameProperty.EVEN, isEven(number));
        properties.put(GameProperty.ODD, isOdd(number));
        return properties;
    }

    private List<GameProperty> getTrueProperties(long currentNumber) {
        return verifyProperties(currentNumber).entrySet().stream()
                .filter(Map.Entry::getValue)
                .map(Map.Entry::getKey)
                .toList();
    }
}
