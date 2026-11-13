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
        String input = scanner.nextLine().trim();

        if(input.isEmpty()){
            return new Params(-1L, null, null);
        }

        String[] data = input.split("\\s+");

        Long number = readNumber(data);
        Integer range = readRange(data);
        List<Property> properties  = readProperties(data);

        return new Params(number, range, properties);
    }

    private Long readNumber(String[] data) {

        if(data.length < 1){
            return null;
        }

        long number = 0L;
        try{
            number = Long.parseLong(data[0]);
            if(number < 0){
                throw new NumberFormatException();
            }
        }catch(NumberFormatException e){
            throw new NumberFormatException("The first parameter should be a natural number or zero.");
        }
        return number;
    }

    private Integer readRange(String[] data) {

        if(data.length < 2){
            return null;
        }

        int range = 0;
        try{
            range = Integer.parseInt(data[1]);
            if(range < 0){
                throw new NumberFormatException();
            }
        }catch(NumberFormatException e){
            throw new NumberFormatException("The second parameter should be a natural number or zero.");
        }
        return range;
    }

    private List<Property> readProperties(String[] data) {

        if(data.length < 3){
            return null;
        }

        List<Property> properties = new ArrayList<>();
        List<String> wrongProperties = new ArrayList<>();

        for(int i = 2; i < data.length; i++){
            Property prop = parseProperty(data, i);
            if (prop != null){
                properties.add(prop);
            } else {
                wrongProperties.add(data[i]);
            }
        }

        if(!wrongProperties.isEmpty()){
            throw new IllegalArgumentException(
                    String.format("The property [%S] is wrong.%nAvailable properties: [%S]",
                            String.join(", ", wrongProperties), Property.getValues()));
        }

        return properties;
    }

    private static Property parseProperty(String[] data, int index) {
        try {
            return Property.valueOf(data[index].toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
