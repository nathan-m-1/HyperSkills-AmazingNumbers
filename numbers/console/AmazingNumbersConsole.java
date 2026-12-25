package numbers.console;

import numbers.controller.AmazingNumbersController;
import numbers.controller.InvalidPropertyType;
import numbers.controller.Property;
import numbers.controller.Result;
import numbers.controller.dto.ErrorDto;
import numbers.controller.dto.NumberResponseDto;
import numbers.controller.dto.NumbersResponseDto;

import java.util.*;
import java.util.stream.Collectors;

public class AmazingNumbersConsole {

    private final String ERROR_PROPS_MESSAGE_01 = "The request contains mutually exclusive properties:";
    private final String ERROR_PROPS_MESSAGE_02 = "There are no numbers with these properties.";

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
                    processResultForOneNumber(params);
                } else if(params.isForRangeNumbers()){
                    processResultForRangeNumbers(params);
                } else if(params.isForRangeAndProperties()){
                    processResultForRangeAndProperties(params);
                }

            } catch(Exception e) {
                System.out.println();
                System.out.println(e.getMessage());
            }

        }

        System.out.printf("%nGoodbye!%n");
    }

    private void processResultForOneNumber(Params params) {
        Result<NumberResponseDto, ErrorDto> result = controller.amazingNumbers(params.number());
        if(result.isSuccess()){
            output.printTrueProperties(params.number(), result.data().properties());
        } else {
            System.out.println(result.errorMessage());
        }
    }

    private void processResultForRangeNumbers(Params params) {
        System.out.println();
        Result<NumbersResponseDto, ErrorDto> result = controller.amazingNumbersWithRange(params.number(), params.range());
        if(result.isSuccess()){
            output.printNumberProperties(result.data());
        } else {
            switch (result.error()) {
                case ErrorDto.NotNaturalNumberDto _ -> System.out.println(result.errorMessage());
                case ErrorDto.InvalidPropertiesDto err -> printInvalidProps(err.invalidPairs());
            }
        }
    }

    private void processResultForRangeAndProperties(Params params) {
        System.out.println();
        Result<NumbersResponseDto, ErrorDto> result = controller.amazingNumbersWithRangeAndProperties(
                params.number(),
                params.range(),
                params.propsPresent(),
                params.propsNotPresent()
        );
        if(result.isSuccess()){
            output.printNumberProperties(result.data());
        } else {
            switch (result.error()) {
                case ErrorDto.NotNaturalNumberDto _ -> System.out.println(result.errorMessage());
                case ErrorDto.InvalidPropertiesDto err -> printInvalidProps(err.invalidPairs());
            }
        }
    }

    private void printInvalidProps(Map<InvalidPropertyType, List<LinkedHashSet<Property>>> invalidProperties) {
        for(var entry: invalidProperties.entrySet()){
            switch(entry.getKey()){
                case PROPS_PRESENT_INVALID -> System.out.println(printPropsPresent(entry.getValue()));
                case PROPS_NOT_PRESENT_INVALID -> System.out.println(printPropsNotPresent(entry.getValue()));
                case OPPOSITE_PROPS -> System.out.println(printOppositeProps(entry.getValue()));
            }
        }
    }

    private String printPropsPresent(List<LinkedHashSet<Property>> props) {
        StringBuilder propsMessage = new StringBuilder(ERROR_PROPS_MESSAGE_01 + " ");
        for (var set : props){
            propsMessage.append("[").append(set.stream()
                    .map(Property::name)
                    .collect(Collectors.joining(", "))).append("]");
        }
        return propsMessage.append(String.format("%n")).append(ERROR_PROPS_MESSAGE_02).toString();
    }

    private String printPropsNotPresent(List<LinkedHashSet<Property>> props) {
        StringBuilder propsMessage = new StringBuilder(ERROR_PROPS_MESSAGE_01 + " ");
        for (var set : props){
            propsMessage.append("[").append(set.stream()
                    .map(prop -> "-" + prop.name())
                    .collect(Collectors.joining(", "))).append("]");
        }
        return propsMessage.append(String.format("%n")).append(ERROR_PROPS_MESSAGE_02).toString();
    }

    private String printOppositeProps(List<LinkedHashSet<Property>> props) {
        StringBuilder propsMessage = new StringBuilder(ERROR_PROPS_MESSAGE_01 + " ");
        for (var set : props){
            var property = new ArrayList<>(set);
            propsMessage.append("[-").append(property.getFirst()).append(", ").append(property.getFirst()).append("]");
        }

        return propsMessage.append(String.format("%n")).append(ERROR_PROPS_MESSAGE_02).toString();
    }

    private void showMenu() {
        output.printMenu();
    }

    private Params showPromptAndReadData() {
        System.out.printf("%nEnter a request: ");
        return input.readData();
    }

}
