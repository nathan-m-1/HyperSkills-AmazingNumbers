package numbers.console;

import numbers.controller.Property;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(){
        this.scanner = new Scanner(System.in);
    }

    public Params readData(){
        Long number = null;
        Integer range = null;
        List<Property> properties = new ArrayList<>();

        String input = scanner.nextLine().trim();

        if(input.isEmpty()){
            return new Params(-1L, null, null);
        }

        String[] data = input.split("\\s+");

        if(data.length >= 1){
            try{
                number = Long.parseLong(data[0]);
                if(number < 0){
                    throw new NumberFormatException();
                }
            }catch(NumberFormatException e){
                throw new NumberFormatException("The first parameter should be a natural number or zero.");
            }
        }

        if(data.length >= 2){
            try{
                range = Integer.parseInt(data[1]);
                if(range < 0){
                    throw new NumberFormatException();
                }
            }catch(NumberFormatException e){
                throw new NumberFormatException("The second parameter should be a natural number or zero.");
            }
        }

        List<String> wrongProperties = new ArrayList<>();

        while(){

        }

        if(data.length >= 3){
            properties.add(parseProperty(data, 2));
        }

        if(data.length >= 4){
            properties.add(parseProperty(data, 3));
        }

        if(!wrongProperties.isEmpty()){
            throw new IllegalArgumentException(
                    String.format("The property [%S] is wrong.%nAvailable properties: [%S]",
                            data[2].toUpperCase(), Property.getValues()));
        }

        return new Params(number, range, properties);
    }

    private static Property parseProperty(String[] data, int index) {
        try {
            return Property.valueOf(data[index].toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    String.format("The property [%S] is wrong.%nAvailable properties: [%S]",
                            data[2].toUpperCase(), Property.getValues()));
        }
    }
}
