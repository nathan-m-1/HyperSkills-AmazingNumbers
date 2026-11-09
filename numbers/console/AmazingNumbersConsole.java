package numbers.console;

import numbers.controller.AmazingNumbersController;
import numbers.controller.GameResultDto;
import numbers.controller.GameResultsDto;
import numbers.controller.Result;

import java.util.List;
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
                } else if(params.isForRangeAndProperty()){
                    printResultForRangeAndProperty(params);
                } else if(params.isForRangeAndTwoProperties()){

                }

            } catch(Exception e) {
                System.out.printf("%n%s%n", e.getMessage());
            }

        }

        System.out.printf("%nGoodbye!%n");
    }

    private void printResultForOneNumber(Params params) {
        try {
            GameResultDto result = revealAmazingNumbers(params.number());
            output.printTrueProperties(params.number(), result.properties());
        } catch(RuntimeException e){
            System.out.printf("%n%s%n", e.getMessage());
        }
    }

    private void printResultForRangeNumbers(Params params) {
        System.out.println();
        for(int i = 0; i < params.range(); i++){
            GameResultsDto result = revealAmazingNumbers(params.number(), params.range());
            System.out.printf(Locale.US,"%,d is %s%n", params.number() + i, String.join(", ", result.trueProperties()));
        }
    }

    private void printResultForRangeAndProperty(Params params) {
        System.out.println();
        int numbersWithProperty = 0;
        int index = 0;
        while(numbersWithProperty < params.range()){
            GameResultDto result = revealAmazingNumbers(params.number() + index);
            List<String> trueProperties = result.trueProperties();
            if(trueProperties.contains(params.firstProperty().name().toLowerCase())){
                String trueProperties = result.properties().s
                System.out.printf(Locale.US,"%,d is %s%n", params.number() + index, String.join(", ", result.trueProperties()));
                numbersWithProperty++;
            }
            index++;
        }
    }

    private void showMenu() {
        output.printMenu();
    }

    private Params showPromptAndReadData() {
        System.out.printf("%nEnter a request: ");
        return input.readData();
    }

    private GameResultsDto revealAmazingNumbers(Long number, int range){
        Result<GameResultsDto> result = controller.amazingNumbersWithRange(number, range);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getValue();
    }

}
