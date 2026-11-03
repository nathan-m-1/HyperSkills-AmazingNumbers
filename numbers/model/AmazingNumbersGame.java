package numbers.model;

public class AmazingNumbersGame {

    public GameResult revealAmazingNumbers(long number){
        return new GameResult(
                isBuzzNumber(number),
                isDuckNumber(number),
                isPalindromic(number),
                isGapful(number),
                isEven(number),
                isOdd(number),
                isSpy(number)
        );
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

    private void validateNaturalNumber(long number){
        if(number <= 0){
            throw new NotNaturalNumberException();
        }
    }

    private boolean isBuzzNumber(long number){
        return isDivisibleBySeven(number) || endsWithSeven(number);
    }
}
