package numbers.model;

public class AmazingNumbersGame {

    public boolean isEven(long number) {
        validateNaturalNumber(number);
        return number % 2 == 0;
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
        String original = String.valueOf(number);
        String reversed = new StringBuilder(original).reverse().toString();
        return original.equals(reversed);
    }

    private void validateNaturalNumber(long number){
        if(number <= 0){
            throw new NotNaturalNumberException("The number must be a natural number greater than zero");
        }
    }
}
