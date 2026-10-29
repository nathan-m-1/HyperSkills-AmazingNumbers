package numbers.console;

import numbers.controller.AmazingNumbersController;
import numbers.controller.GameResultDto;
import numbers.controller.Result;

import java.util.Locale;

public class AmazingNumbersConsole {

    private final AmazingNumbersController controller;
    private final ConsoleInput input;
    private final ConsoleOutput output;

    public AmazingNumbersConsole(AmazingNumbersController controller) {
        this.controller = controller;
        input = new ConsoleInput();
        output = new ConsoleOutput();
    }

    public void start(){

        System.out.printf("%nWelcome to Amazing Numbers!%n");
        showMenu();
        Long[] numbers = {};

        while(numbers.length == 0 || numbers[0] != 0){

            try{
                numbers = showPromptAndReadOption();

                if(numbers.length == 0){
                    showMenu();
                    continue;
                }

                if(numbers.length == 1 && numbers[0] == 0) {
                    continue;
                }

                if(numbers.length == 1){
                    printResultForOneNumber(numbers);
                }

                if(numbers.length == 2){
                    printResultForRangeNumbers(numbers);
                }

            } catch(Exception e) {
                System.out.printf("%n%s%n", e.getMessage());
            }

        }

        System.out.printf("%nGoodbye!%n");
    }

    private void printResultForOneNumber(Long[] numbers) {
        try {
            GameResultDto result = revealAmazingNumbers(numbers[0]);
            output.printTrueProperties(numbers[0], result);
        } catch(RuntimeException e){
            System.out.printf("%n%s%n", e.getMessage());
        }
    }

    private void printResultForRangeNumbers(Long[] numbers) {
        System.out.println();
        for(int i = 0; i < numbers[1]; i++){
            GameResultDto result = revealAmazingNumbers(numbers[0] + i);
            System.out.printf(Locale.US,"%,d is %s%n", numbers[0] + i, String.join(", ", result.trueProperties()));
        }
    }

    private void showMenu() {
        output.printMenu();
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
