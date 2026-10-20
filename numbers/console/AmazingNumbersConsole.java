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

        System.out.println("Enter a natural number:");

        try {
            int number = input.readIntInput();
            String properties = String.format("Properties of %d%n", number) +
                    checkEvenNumber(number) +
                    checkBuzzNumber(number) +
                    checkDuckNumber(number);
            System.out.print(properties);
        } catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }

    private String checkEvenNumber(int number) {
        Result<Boolean> result = controller.isEven(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return String.format("\teven: %b%n", result.getValue()) +
                String.format("\t odd: %b%n", !result.getValue());
    }

    private String checkBuzzNumber(int number){
        boolean isDivisibleBySeven = isDivisibleBySeven(number);
        boolean endsWithSeven = endsWithSeven(number);
        return String.format("\tbuzz: %b%n", isDivisibleBySeven || endsWithSeven);
    }

    private boolean isDivisibleBySeven(int number){
        Result<Boolean> result = controller.isDivisibleBySeven(number);
        if(!result.isSuccess()) {
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getValue();
    }

    private boolean endsWithSeven(int number){
        Result<Boolean> result = controller.endsWithSeven(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getValue();
    }

    private String checkDuckNumber(int number){
        Result<Boolean> result = controller.isDuckNumber(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return String.format("\tduck: %b%n", result.getValue());
    }
}
