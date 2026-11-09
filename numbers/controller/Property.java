package numbers.controller;

import java.util.Arrays;
import java.util.stream.Collectors;

public enum Property {
    BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, EVEN, ODD, SUNNY, SQUARE;

    public static String getValues(){
        return Arrays.stream(values())
                .map(Enum::name)
                .collect(Collectors.joining(", "));
    }
}
