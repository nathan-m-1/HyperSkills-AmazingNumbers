package numbers.console;

import numbers.controller.Property;
import numbers.controller.dto.NumbersResponseDto;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class ConsoleOutput {

    public void printMenu(){
        System.out.printf("%nSupported requests:%n");
        System.out.printf("- enter a natural number to know its properties;%n");
        System.out.printf("- enter two natural numbers to obtain the properties of the list:%n");
        System.out.printf("\t* the first parameter represents a starting number;%n");
        System.out.printf("\t* the second parameter shows how many consecutive numbers are to be processed;%n");
        System.out.printf("- two natural numbers and properties to search for;%n");
        System.out.printf("- a property preceded by minus must not be present in numbers;%n");
        System.out.printf("- separate the parameters with one space;%n");
        System.out.printf("- enter 0 to exit.%n");
    }

    public void printTrueProperties(Long number, Map<Property, Boolean> props){
        String properties = String.format(Locale.US, """
                    
                    Properties of %,d
                    buzz: %s
                    duck: %s
                    palindromic: %s
                    gapful: %s
                    spy: %s
                    square: %s
                    sunny: %s
                    jumping: %s
                    happy: %s
                    sad: %s
                    even: %s
                    odd: %s""",
                number,
                props.get(Property.BUZZ),
                props.get(Property.DUCK),
                props.get(Property.PALINDROMIC),
                props.get(Property.GAPFUL),
                props.get(Property.SPY),
                props.get(Property.SQUARE),
                props.get(Property.SUNNY),
                props.get(Property.JUMPING),
                props.get(Property.HAPPY),
                props.get(Property.SAD),
                props.get(Property.EVEN),
                props.get(Property.ODD)
        );
        System.out.println(properties);
    }

    public void printNumberProperties(NumbersResponseDto dto ){
        for(Map.Entry<Long, List<Property>> entry: dto.numbers().entrySet()){
            String properties = entry.getValue().stream()
                    .map(Property::name)
                    .map(String::toLowerCase)
                    .collect(Collectors.joining(", "));
            System.out.printf(Locale.US,"\t%,d is %s%n", entry.getKey(), String.join(", ", properties));
        }
    }
}
