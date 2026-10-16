package numbers.model;

public class AmazingNumbersGame {

    public boolean isEven(int number) {
        return number % 2 == 0;
    }

    public boolean isDivisibleBySeven(int number) {
        return number % 7 == 0;
    }

    public boolean endsWithSeven(int number) {
        return number % 10 == 7;
    }
}
