package numbers.console;

import numbers.controller.AmazingNumbersController;
import numbers.controller.GameResultDto;
import numbers.controller.Result;

import java.util.Locale;

public class AmazingNumbersConsole {

    private final AmazingNumbersController controller;
    private final ConsoleInput input;

    public AmazingNumbersConsole(AmazingNumbersController controller) {
        this.controller = controller;
        input = new ConsoleInput();
    }

    public void start(){

        showMenu();
        Long[] numbers = showPromptAndReadOption();

        while(numbers.length == 0 || numbers[0] != 0){

            if(numbers.length == 0){
                showPromptAndReadOption();
                continue;
            }

            if(numbers.length == 1){
                printResultForOneNumber(numbers);
            }

            if(numbers.length == 2){
                printResultForRangeNumbers(numbers);
            }

            numbers = showPromptAndReadOption();
        }

        System.out.printf("%nGoodbye!");
    }

    private void printResultForOneNumber(Long[] numbers) {
        try {
            GameResultDto result = revealAmazingNumbers(numbers[0]);
            String properties = String.format(Locale.US, """
                    Properties of %,d
                    buzz: %s
                    duck: %s
                    palindromic: %s
                    gapful: %s
                    even: %s
                    odd: %s
                   """,
                    numbers[0],
                    result.isBuzz(),
                    result.isDuck(),
                    result.isPalindromic(),
                    result.isGapful(),
                    result.isEven(),
                    result.isOdd()
            );
            System.out.println(properties);
        } catch(RuntimeException e){
            System.out.printf("%n%s%n", e.getMessage());
        }
    }

    private void printResultForRangeNumbers(Long[] numbers) {
        for(int i = 0; i < Math.abs(numbers[0] - numbers[1]); i++){
            GameResultDto result = revealAmazingNumbers(numbers[0] + i);
            System.out.printf(Locale.US,"%,d is %s%n", numbers[0] + i, String.join(", ", result.trueProperties()));
        }
    }

    private static void showMenu() {
        System.out.printf("%nWelcome to Amazing Numbers!%n%n");
        System.out.printf("Supported requests:%n");
        System.out.printf("- enter a natural number to know its properties;%n");
        System.out.printf("- enter two natural numbers to obtain the properties of the list:%n");
        System.out.printf("\t* the first parameter represents a starting number;%n");
        System.out.printf("\t* the second parameter shows how many consecutive numbers are to be processed;%n");
        System.out.printf("- separate the parameters with one space;%n");
        System.out.printf("- enter 0 to exit.%n");
    }

    private Long[] showPromptAndReadOption() {
        System.out.printf("%nEnter a request: ");
        return input.readNumbers();
    }

    private GameResultDto revealAmazingNumbers(Long number){
        Result<GameResultDto> result = controller.revealAmazingNumbers(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getValue();
    }

}
