package numbers.model;

public class AmazingNumbersGame {

    public boolean isEven(int number) {
        validateNaturalNumber(number);
        return number % 2 == 0;
    }

    public boolean isDivisibleBySeven(int number) {
        validateNaturalNumber(number);
        return number % 7 == 0;
    }

    public boolean endsWithSeven(int number) {
        validateNaturalNumber(number);
        return number % 10 == 7;
    }

    public boolean isDuckNumber(int number){
        validateNaturalNumber(number);
        return String.valueOf(number).contains("0");
    }

    public boolean isPalindromic(int number){
        String original = String.valueOf(number);
        String reversed = new StringBuilder(original).reverse().toString();
        return original.equals(reversed);
    }

    private void validateNaturalNumber(int number){
        if(number <= 0){
            throw new NotNaturalNumberException("The number must be a natural number greater than zero");
        }
    }
}
