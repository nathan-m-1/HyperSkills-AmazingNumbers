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

        try {
            checkEvenNumber(number);
            checkBuzzNumber(number);
        } catch(RuntimeException e){
            System.out.println(e.getMessage());
        }
    }

    private void checkEvenNumber(int number) {
        Result<Boolean> result = controller.isEven(number);
        if(result.isSuccess()){
            System.out.printf("This number is %s.%n", result.getValue() ? "Even" : "Odd");
        } else {
            throw new RuntimeException(result.getErrorMessage());
        }
    }

    private void checkBuzzNumber(int number){
        Boolean isDivisibleBySeven = isDivisibleBySeven(number);
        Boolean endsWithSeven = endsWithSeven(number);

        StringBuilder sb = new StringBuilder();
        if(isDivisibleBySeven || endsWithSeven){
            sb.append(String.format("It is a Buzz number.%n"));
        } else {
            sb.append(String.format("It is not a Buzz number.%n"));
        }

        sb.append(String.format("Explanation:%n"));

        if(isDivisibleBySeven && endsWithSeven){
            sb.append(String.format("%d is divisible by 7 and ends with 7.", number));
        } else if (isDivisibleBySeven){
            sb.append(String.format("%d is divisible by 7.", number));
        } else if(endsWithSeven){
            sb.append(String.format("%d ends with 7.", number));
        } else {
           sb.append(String.format("%d is neither divisible by 7 nor does it end with 7.", number));
        }

        System.out.println(sb.toString());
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
}
