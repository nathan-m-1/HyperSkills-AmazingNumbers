package numbers.console;

import java.util.Scanner;

public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(){
        this.scanner = new Scanner(System.in);
    }

    public long readIntInput(){
        try {
            return Long.parseLong(scanner.nextLine());
        } catch(NumberFormatException e) {
            throw new NumberFormatException("The first parameter should be a natural number or zero.");
        }
    }

    public Long[] readNumbers(){
        String input = scanner.nextLine().trim();

        if(input.isEmpty()){
            return new Long[0];
        }

        String[] numbers = input.split("\\s+");
        Long[] result = new Long[numbers.length];

        for(int i = 0; i < numbers.length; i++){
            try{
                result[i] = Long.parseLong(numbers[i]);
                if(result[i] < 0){
                    throw new NumberFormatException();
                }
            }catch(NumberFormatException e){
                throw new NumberFormatException("The " + (i == 0 ? "first" : "second") + " parameter should be a natural number or zero.");
            }
        }

        return result;
    }
}
