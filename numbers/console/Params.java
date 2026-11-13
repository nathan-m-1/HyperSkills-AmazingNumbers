package numbers.console;

import numbers.controller.Property;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public record Params(Long number, Integer range, List<Property> properties) {

    public boolean isOnlyOneNumber(){
        return number != null && range == null && isPropertiesNull();
    }

    public boolean isForRangeNumbers(){
        return Stream.of(number, range).allMatch(Objects::nonNull) && isPropertiesNull();
    }

    public boolean isForRangeAndProperties(){
        return Stream.of(number, range).allMatch(Objects::nonNull) && (properties != null && !properties.isEmpty());
    }

    private boolean isPropertiesNull() {
        return properties == null || properties.stream().allMatch(Objects::isNull);
    }
}
