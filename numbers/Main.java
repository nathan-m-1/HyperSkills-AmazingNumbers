package numbers;

import numbers.application.AmazingNumbersService;
import numbers.console.AmazingNumbersConsole;
import numbers.controller.AmazingNumbersController;
import numbers.model.AmazingNumbersGame;
import numbers.model.NumberPropertyChecker;

public class Main {
    public static void main2(String[] args) {

        AmazingNumbersGame game = new AmazingNumbersGame();
        AmazingNumbersService service = new AmazingNumbersService(game);
        AmazingNumbersController controller = new AmazingNumbersController(service);

        AmazingNumbersConsole console = new AmazingNumbersConsole(controller);
        console.start();
    }

    public static void main(String[] args) {

        System.out.println(NumberPropertyChecker.isHappy(4));
    }
}
