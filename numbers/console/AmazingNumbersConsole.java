package numbers.console;

import numbers.controller.AmazingNumbersController;
import numbers.controller.NumberResponseDto;
import numbers.controller.GameResultsDto;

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
        Params params = new Params(-1L, null, null, null);

        while(params.number() != 0){

            try{
                params = showPromptAndReadData();

                if(params.number() == -1){
                    showMenu();
                    continue;
                }

                if(params.number() == 0) {
                    continue;
                }

                if(params.isOnlyOneNumber()){
                    printResultForOneNumber(params);
                } else if(params.isForRangeNumbers()){
                    printResultForRangeNumbers(params);
                } else if(params.isForRangeAndProperties()){
                    printResultForRangeAndProperties(params);
                }

            } catch(Exception e) {
                System.out.printf("%n%s%n", e.getMessage());
            }

        }

        System.out.printf("%nGoodbye!%n");
    }

    private void printResultForOneNumber(Params params) {
        NumberResponseDto result = controller.amazingNumbers(params.number()).orElseThrow();
        output.printTrueProperties(params.number(), result.properties());
    }

    private void printResultForRangeNumbers(Params params) {
        System.out.println();
        GameResultsDto result = controller.amazingNumbersWithRange(params.number(), params.range()).orElseThrow();
        output.printNumberProperties(result);
    }

    private void printResultForRangeAndProperties(Params params) {
        System.out.println();
        GameResultsDto result = controller.amazingNumbersWithRangeAndProperties(
                params.number(),
                params.range(),
                params.propsPresent(),
                params.propsNotPresent()
        ).orElseThrow();
        output.printNumberProperties(result);
    }

    private void showMenu() {
        output.printMenu();
    }

    private Params showPromptAndReadData() {
        System.out.printf("%nEnter a request: ");
        return input.readData();
    }

}
