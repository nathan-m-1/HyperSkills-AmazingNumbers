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
            System.out.println("This number is not natural!");
            throw e;
        }
    }
}
