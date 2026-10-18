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

        System.out.println(checkEvenNumber(number));
        System.out.println(checkBuzzNumber(number));
    }

    private String checkEvenNumber(int number) {
        Result<Boolean> result = controller.isEven(number);
        if(result.isSuccess()){
            return String.format("This number is %s.", result.getValue() ? "Even" : "Odd");
        } else {
            return result.getErrorMessage();
        }
    }

    private String checkBuzzNumber(int number){
        Boolean isDivisibleBySeven = isDivisibleBySeven(number);
        Boolean endsWithSeven = endsWithSeven(number);

        StringBuilder sb = new StringBuilder();
        if(isDivisibleBySeven || endsWithSeven){
            sb.append("It is a Buzz number.%n");
        } else {
            sb.append("It is not a Buzz number.%n");
        }

        sb.append("Explanation:%n");

        if(isDivisibleBySeven && endsWithSeven){
            sb.append(String.format("%d is divisible by 7 and ends with 7.", number));
        } else if (isDivisibleBySeven){
            sb.append(String.format("%d is divisible by 7.", number));
        } else if(endsWithSeven){
            sb.append(String.format("%d ends with 7.", number));
        } else {
           sb.append(String.format("%d is neither divisible by 7 nor does it end with 7.", number));
        }

        return sb.toString();
    }

    private Boolean isDivisibleBySeven(int number){
        Result<Boolean> result = controller.isDivisibleBySeven(number);

        if(result.isSuccess()){
            return result.getValue();
        } else {
            System.out.println(result.getErrorMessage());
            throw new RuntimeException();
        }
    }

    private Boolean endsWithSeven(int number){
        Result<Boolean> result = controller.endsWithSeven(number);

        if(result.isSuccess()){
            return result.getValue();
        } else {
            System.out.println(result.getErrorMessage());
            throw new RuntimeException();
        }
    }
}
