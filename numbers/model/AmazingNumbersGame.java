package numbers.model;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

public class AmazingNumbersGame {

    public GameResult amazingNumbers(long number){
        validateNaturalNumber(number);
        int properties = verifyProperties(number);
        return new GameResult(number, toGamePropertyMap(properties));
    }

    public GameResults amazingNumbersWithRange(long number, int range){
        validateNaturalNumber(number);

        int numbersWithProperty = 0;
        Map<Long, List<GameProperty>> numbersFiltered = new LinkedHashMap<>();

        while(numbersWithProperty < range){
            int properties = verifyProperties(number);
            if(properties != 0) {
                numbersFiltered.put(number, toGamePropertyList(properties));
                numbersWithProperty++;
            }
            number++;
        }

        return new GameResults(numbersFiltered);
    }

    public GameResults amazingNumbersWithRangeAndProperties(long number, int range, List<GameProperty> propFilter){
        validateNaturalNumber(number);

        if(GameProperty.areInvalidPairs(propFilter)){
            String nameProps = propFilter.stream()
                    .map(Enum::name)
                    .collect(Collectors.joining(", "));
            throw new InvalidPropertiesException(nameProps);
        }

        int numbersWithProperty = 0;
        Map<Long, List<GameProperty>> numbersFiltered = new LinkedHashMap<>();

        long inicio = System.nanoTime();
        long process = 0;
        System.out.printf("range: %d %n", range);
        while(numbersWithProperty < range){
            int properties = verifyProperties(number);
            boolean hasRequestedProperties = checkRequestedProperties(properties, propFilter);
            if(hasRequestedProperties) {
                numbersFiltered.put(number, toGamePropertyList(properties));
                numbersWithProperty++;
            }
            number++;
            process++;
            if(process % 10000000 == 0){
                System.out.printf("numero-actual: %,d, num-procesados: %,d, number-with-property: %d %n", number ,process, numbersWithProperty);
            }
        }

        Duration total = Duration.ofNanos(System.nanoTime() - inicio);
        System.out.printf("Termino en %d min %d s %d ms%n", total.toMinutes(), total.toSecondsPart(), total.toMillisPart());
        return new GameResults(numbersFiltered);
    }

    private static boolean checkRequestedProperties(int properties, List<GameProperty> propFilter) {
        for(GameProperty gameProp: propFilter){
            if((properties & (1 << gameProp.ordinal())) == 0){
                return false;
            }
        }
        return true;
    }

    public boolean isEven(long number) {
        return number % 2 == 0;
    }

    public boolean isOdd(long number) {
        return !isEven(number);
    }

    public boolean isDivisibleBySeven(long number) {
        return number % 7 == 0;
    }

    public boolean endsWithSeven(long number) {
        return number % 10 == 7;
    }

    public boolean isDuck(long number){
        while(number > 0){
            if(number % 10 == 0){
                return true;
            }
            number /= 10;
        }
        return false;
    }

    public boolean isPalindromic(long number){
        if(number != 0 && number % 10 == 0) {
            return false;
        }

        long divisor = 1;

        while(number / divisor >= 10){
            divisor *= 10;
        }

        while(number > 0){
            long first = number / divisor;
            long last = number % 10;

            if(first != last){
                return false;
            }

            number = (number % divisor) / 10;
            divisor /= 100;
        }

        return true;
    }

    public boolean isGapful(long number){
        if(number < 100){
            return false;
        }
        long originalNumber = number;
        int lastDigit = (int) (number % 10);

        while(number >= 10){
            number /= 10;
        }

        int divisor = (int) number * 10 + lastDigit;

        return (originalNumber % divisor) == 0;
    }

    public boolean isSpy(long number){

        long sum = 0;
        long multi = 1;
        int digit;
        while(number > 0){
            digit = (int) (number % 10);
            sum += digit;
            multi *= digit;
            number /= 10;
        }
        return sum == multi;
    }

    public boolean isSunny(long number){
        return isSquare(number + 1);
    }

    public boolean isSquare(long number){
        double sqrt = Math.sqrt(number);
        return sqrt % 1 == 0;
    }

    public boolean isBuzz(long number){
        return isDivisibleBySeven(number) || endsWithSeven(number);
    }

    public boolean isJumping(long number){

        if (number < 10) {
            return true;
        }

        int previous = (int) (number % 10);
        number /= 10;

        while(number > 0){
            int current = (int) (number % 10);
            number /= 10;
            if(Math.abs(previous - current) != 1) {
                return false;
            }
            previous = current;
        }

        return true;
    }

    private int verifyProperties(long number) {

        int properties = 0;

        if(isBuzz(number)){
            properties |= 1 << GameProperty.BUZZ.ordinal();
        }
        if(isDuck(number)){
            properties |= 1 << GameProperty.DUCK.ordinal();
        }
        if(isPalindromic(number)){
            properties |= 1 << GameProperty.PALINDROMIC.ordinal();
        }
        if(isGapful(number)){
            properties |= 1 << GameProperty.GAPFUL.ordinal();
        }
        if(isSpy(number)){
            properties |= 1 << GameProperty.SPY.ordinal();
        }
        if(isSquare(number)){
            properties |= 1 << GameProperty.SQUARE.ordinal();
        }
        if(isSunny(number)){
            properties |= 1 << GameProperty.SUNNY.ordinal();
        }
        if(isJumping(number)){
            properties |= 1 << GameProperty.JUMPING.ordinal();
        }
        if(isEven(number)){
            properties |= 1 << GameProperty.EVEN.ordinal();
        }
        if(isOdd(number)){
            properties |= 1 << GameProperty.ODD.ordinal();
        }

        return properties;
    }

    private List<GameProperty> toGamePropertyList(int properties){
        List<GameProperty> gameProperties = new ArrayList<>();

        for(GameProperty prop: GameProperty.values()){
            if((properties & (1 << prop.ordinal())) != 0){
                gameProperties.add(prop);
            }
        }
        return gameProperties;
    }

    private Map<GameProperty, Boolean>  toGamePropertyMap(int properties){
        Map<GameProperty, Boolean> propsMap = new HashMap<>();

        for(GameProperty prop: GameProperty.values()){
            if((properties & (1 << prop.ordinal())) != 0){
                propsMap.put(prop, true);
            } else {
                propsMap.put(prop, false);
            }
        }
        return propsMap;
    }

    private void validateNaturalNumber(long number){
        if(number <= 0){
            throw new NotNaturalNumberException();
        }
    }
}
