package numbers.console;

import numbers.controller.Property;

import java.util.Objects;
import java.util.stream.Stream;

public record Params(Long number, Integer range, Property firstProperty, Property secondProperty) {

    public boolean isOnlyOneNumber(){
        return number != null && Stream.of(range, firstProperty, secondProperty).allMatch(Objects::isNull);
    }

    public boolean isForRangeNumbers(){
        return Stream.of(number, range).allMatch(Objects::nonNull) && Stream.of(firstProperty, secondProperty).allMatch(Objects::isNull);
    }

    public boolean isForRangeAndProperty(){
        return Stream.of(number, range, firstProperty).allMatch(Objects::nonNull) && secondProperty == null;
    }

    public boolean isForRangeAndTwoProperties(){
        return Stream.of(number, range, firstProperty, secondProperty).allMatch(Objects::nonNull);
    }
}
