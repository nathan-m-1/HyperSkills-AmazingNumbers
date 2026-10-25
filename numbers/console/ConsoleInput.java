package numbers.console;

import java.util.Scanner;

public class ConsoleInput {

    private final Scanner scanner;

    public ConsoleInput(){
        this.scanner = new Scanner(System.in);
    }

    public int readIntInput(){
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch(NumberFormatException e) {
            throw new NumberFormatException("The first parameter should be a natural number or zero.");
        }
    }
}
