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
            return new Params(-1L, null, null, null);
        }

        String[] data = input.split("\\s+");

        Long number = readNumber(data);
        Integer range = readRange(data);

        List<String> wrongProps = new ArrayList<>();
        List<Property> presentProps = readPresentProperties(data, wrongProps);
        List<Property> notPresentProps = readNotPresentProperties(data, wrongProps);

        checkWrongProps(wrongProps);

        return new Params(number, range, presentProps, notPresentProps);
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

    private List<Property> readPresentProperties(String[] data, List<String> wrongProps ) {
        return readProperties(data, wrongProps, false);
    }

    private List<Property> readNotPresentProperties(String[] data, List<String> wrongProps ) {
        return readProperties(data, wrongProps, true);
    }

    private List<Property> readProperties(String[] data, List<String> wrongProps, boolean processNotPresentProps) {

        if(data.length < 3){
            return null;
        }

        List<Property> props = new ArrayList<>();

        for(int i = 2; i < data.length; i++){
            boolean hasHyphen = data[i].startsWith("-");
            if(hasHyphen != processNotPresentProps){
                continue;
            }

            String prop = hasHyphen ? data[i].substring(1) : data[i];
            Property property = parseProperty(prop);
            if (property != null){
                props.add(property);
            } else {
                wrongProps.add(data[i]);
            }
        }

        return props;
    }

    private static void checkWrongProps(List<String> wrongProperties) {
        if(!wrongProperties.isEmpty()){
            throw new IllegalArgumentException(
                    String.format("The property [%S] is wrong.%nAvailable properties: [%S]",
                            String.join(", ", wrongProperties), Property.getValues()));
        }
    }

    private static Property parseProperty(String data) {
        try {
            return Property.valueOf(data.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
