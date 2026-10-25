package numbers.console;

import numbers.controller.AmazingNumbersController;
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

        System.out.printf("Welcome to Amazing Numbers!%n%n");
        System.out.printf("Supported requests:%n");
        System.out.printf("- enter a natural number to know its properties;%n");
        System.out.printf("- enter 0 to exit.%n");
        int number = showPromtAndReadOption();

        try {
            while(number != 0){
                String properties = String.format(Locale.US, "Properties of %,d%n", number) +
                        checkEvenNumber(number) +
                        checkBuzzNumber(number) +
                        checkDuckNumber(number) +
                        checkPalindromicNumber(number);
                System.out.print(properties);
                number = showPromtAndReadOption();
            }
        } catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }

    private int showPromtAndReadOption() {
        System.out.print("Enter a request:");
        int number = input.readIntInput();
        return number;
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

    private String checkPalindromicNumber(int number){
        Result<Boolean> result = controller.isPalindromic(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return String.format("\tpalindromic: %b%n", result.getValue());
    }
}
