package numbers.model;

public class AmazingNumbersGame {

    boolean isEven(int number) {
        return number % 2 == 0;
    }

    GameResult verifyBuzzNumber(int number) {
        if (number % 7 == 0) {}

        return new GameResult(false, false);
    }
}
