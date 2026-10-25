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
}
