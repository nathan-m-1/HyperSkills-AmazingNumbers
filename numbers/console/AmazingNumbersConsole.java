package numbers.console;

import numbers.controller.AmazingNumbersController;
import numbers.controller.Result;

public class AmazingNumbersConsole {

    private final AmazingNumbersController controller;
    private final ConsoleInput input;

    public AmazingNumbersConsole(AmazingNumbersController controller) {
        this.controller = controller;
        input = new ConsoleInput();
    }

    public void start(){

        System.out.println("Enter a natural number: ");
        int number = input.readIntInput();
        System.out.printf("Properties of %d", number);

        try {
            checkEvenNumber(number);
            checkBuzzNumber(number);
            checkDuckNumber(number);
        } catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }

    private void checkEvenNumber(int number) {
        Result<Boolean> result = controller.isEven(number);
        if(result.isSuccess()){
            System.out.printf("even: %b%n", result.getValue());
            System.out.printf(" odd: %b%n", !result.getValue());
        } else {
            throw new RuntimeException(result.getErrorMessage());
        }
    }

    private void checkBuzzNumber(int number){
        Boolean isDivisibleBySeven = isDivisibleBySeven(number);
        Boolean endsWithSeven = endsWithSeven(number);
        System.out.printf("buzz: %b%n", isDivisibleBySeven || endsWithSeven);
    }

    private Boolean isDivisibleBySeven(int number){
        Result<Boolean> result = controller.isDivisibleBySeven(number);
        if(result.isSuccess()){
            return result.getValue();
        } else {
            throw new RuntimeException(result.getErrorMessage());
        }
    }

    private Boolean endsWithSeven(int number){
        Result<Boolean> result = controller.endsWithSeven(number);
        if(result.isSuccess()){
            return result.getValue();
        } else {
            throw new RuntimeException(result.getErrorMessage());
        }
    }

    private void checkDuckNumber(int number){
        Result<Boolean> result = controller.isDuckNumber(number);
        if(result.isSuccess()){
            System.out.printf("duck: %b", result.getValue());
        } else {
            throw new RuntimeException(result.getErrorMessage());
        }
    }
}
