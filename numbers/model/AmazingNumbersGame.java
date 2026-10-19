package numbers.model;

public class AmazingNumbersGame {

    public boolean isEven(int number) {
        validNaturalNumber(number);
        return number % 2 == 0;
    }

    public boolean isDivisibleBySeven(int number) {
        validNaturalNumber(number);
        return number % 7 == 0;
    }

    public boolean endsWithSeven(int number) {
        validNaturalNumber(number);
        return number % 10 == 7;
    }

    public boolean isDuckNumber(int number){
        validNaturalNumber(number);
        return String.valueOf(number).contains("0");
    }

    private void validNaturalNumber(int number){
        if(number <= 0){
            throw new NotNaturalNumberException("The number must be a natural number greater than zero");
        }
    }
}
