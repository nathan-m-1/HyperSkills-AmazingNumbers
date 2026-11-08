package numbers.model;

import java.util.*;

public class AmazingNumbersGame {

    public GameResult amazingNumbers(long number){

        List<Property> properties = new ArrayList<>();
        properties.add(new Property(GameProperty.BUZZ, isBuzzNumber(number)));
        properties.add(new Property(GameProperty.DUCK, isDuckNumber(number)));
        properties.add(new Property(GameProperty.PALINDROMIC, isPalindromic(number)));
        properties.add(new Property(GameProperty.GAPFUL, isGapful(number)));
        properties.add(new Property(GameProperty.EVEN, isEven(number)));
        properties.add(new Property(GameProperty.ODD, isOdd(number)));
        properties.add(new Property(GameProperty.SPY, isSpy(number)));
        properties.add(new Property(GameProperty.SUNNY, isSunny(number)));
        properties.add(new Property(GameProperty.SQUARE, isSquare(number)));

        return new GameResult(number, properties);
    }

    public GameResults amazingNumbersWithRange(long number, int range){

        int numbersWithProperty = 0;
        int index = 0;
        Map<Long, List<Property>> numbersFiltered = new HashMap<>();

        while(numbersWithProperty < range){
            long currentNumber = number + index;
            GameResult result = amazingNumbers(currentNumber);
            List<Property> properties = result.properties()
                    .stream()
                    .filter(Property::value)
                    .toList();
            if(!properties.isEmpty()) {
                numbersFiltered.put(currentNumber, properties);
                numbersWithProperty++;
            }
            index++;
        }

        return new GameResults(numbersFiltered);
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

    private void validateNaturalNumber(long number){
        if(number <= 0){
            throw new NotNaturalNumberException();
        }
    }

    private boolean isBuzzNumber(long number){
        return isDivisibleBySeven(number) || endsWithSeven(number);
    }
}
