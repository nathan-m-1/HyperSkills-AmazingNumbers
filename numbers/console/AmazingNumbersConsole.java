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

        showMenu();
        long number = showPromptAndReadOption();

        while(number != 0){
            try {
                String properties = String.format(Locale.US, "%nProperties of %,d%n", number) +
                        checkEvenNumber(number) +
                        checkBuzzNumber(number) +
                        checkDuckNumber(number) +
                        checkPalindromicNumber(number);
                System.out.println(properties);
            } catch(RuntimeException e){
                System.out.printf("%n%s%n", e.getMessage());
            }
            number = showPromptAndReadOption();
        }

        System.out.printf("%nGoodbye!");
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

    private long showPromptAndReadOption() {
        System.out.printf("%nEnter a request: ");
        return input.readIntInput();
    }

    private String checkEvenNumber(long number) {
        Result<Boolean> result = controller.isEven(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return String.format("\teven: %b%n", result.getValue()) +
                String.format("\t odd: %b%n", !result.getValue());
    }

    private String checkBuzzNumber(long number){
        boolean isDivisibleBySeven = isDivisibleBySeven(number);
        boolean endsWithSeven = endsWithSeven(number);
        return String.format("\tbuzz: %b%n", isDivisibleBySeven || endsWithSeven);
    }

    private boolean isDivisibleBySeven(long number){
        Result<Boolean> result = controller.isDivisibleBySeven(number);
        if(!result.isSuccess()) {
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getValue();
    }

    private boolean endsWithSeven(long number){
        Result<Boolean> result = controller.endsWithSeven(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return result.getValue();
    }

    private String checkDuckNumber(long number){
        Result<Boolean> result = controller.isDuckNumber(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return String.format("\tduck: %b%n", result.getValue());
    }

    private String checkPalindromicNumber(long number){
        Result<Boolean> result = controller.isPalindromic(number);
        if(!result.isSuccess()){
            throw new RuntimeException(result.getErrorMessage());
        }
        return String.format("\tpalindromic: %b", result.getValue());
    }
}
