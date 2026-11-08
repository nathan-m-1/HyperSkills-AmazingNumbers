package numbers.console;

import numbers.controller.GameResultDto;

import java.util.Locale;

public class ConsoleOutput {

    public void printMenu(){
        System.out.printf("%nSupported requests:%n");
        System.out.printf("- enter a natural number to know its properties;%n");
        System.out.printf("- enter two natural numbers to obtain the properties of the list:%n");
        System.out.printf("\t* the first parameter represents a starting number;%n");
        System.out.printf("\t* the second parameter shows how many consecutive numbers are to be processed;%n");
        System.out.printf("- two natural numbers and a property to search for;%n");
        System.out.printf("- two natural numbers and two properties to search for;%n");
        System.out.printf("- separate the parameters with one space;%n");
        System.out.printf("- enter 0 to exit.%n");
    }

    public void printTrueProperties(Long number, GameResultDto result){
        String properties = String.format(Locale.US, """
                    
                    Properties of %,d
                    buzz: %s
                    duck: %s
                    palindromic: %s
                    gapful: %s
                    spy: %s
                    even: %s
                    odd: %s""",
                number,
                result.isBuzz(),
                result.isDuck(),
                result.isPalindromic(),
                result.isGapful(),
                result.isSpy(),
                result.isEven(),
                result.isOdd()
        );
        System.out.println(properties);
    }
}
