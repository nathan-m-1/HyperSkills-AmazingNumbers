package numbers;

import numbers.application.AmazingNumbersService;
import numbers.console.AmazingNumbersConsole;
import numbers.controller.AmazingNumbersController;
import numbers.model.AmazingNumbersGame;

public class Main {
    public static void main(String[] args) {

        AmazingNumbersGame game = new AmazingNumbersGame();
        AmazingNumbersService service = new AmazingNumbersService(game);
        AmazingNumbersController controller = new AmazingNumbersController(service);

        AmazingNumbersConsole console = new AmazingNumbersConsole(controller);
        console.start();
    }


    public static void main3(String[] args) {

        short first = 0;
        long number = 72321;
        long numberTemp = number;
        int count = 0;
        while(numberTemp > 10){
            numberTemp /= 10;
            count++;
        }
        first = (short) (numberTemp % 10);

        System.out.println("count: " + count);
        long rest = (long) Math.pow(10, count);
        System.out.println("rest: " + rest);
        number %= rest;

        System.out.println(first);
        System.out.println(number);
    }

    public static void main2(String[] args) {

        AmazingNumbersGame game = new AmazingNumbersGame();
        boolean result = game.isGapful2(7881);
        System.out.println(result);
    }
}
