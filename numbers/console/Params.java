package numbers.console;

import numbers.controller.Property;

import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public record Params(Long number, Integer range, List<Property> propsPresent, List<Property> propsNotPresent) {

    public boolean isOnlyOneNumber(){
        return number != null && range == null && isPropertiesNull();
    }

    public boolean isForRangeNumbers(){
        return Stream.of(number, range).allMatch(Objects::nonNull) && isPropertiesNull();
    }

    public boolean isForRangeAndProperties(){
        return Stream.of(number, range).allMatch(Objects::nonNull) && isSomePropertiesNotNull();
    }

    private boolean isPropertiesNull() {
        boolean isPropsPresent = propsPresent == null || propsPresent.stream().allMatch(Objects::isNull);
        boolean isPropsNotPresent = propsNotPresent == null || propsNotPresent.stream().allMatch(Objects::isNull);
        return isPropsPresent && isPropsNotPresent;
    }

    private boolean isSomePropertiesNotNull() {
        boolean isPropsPresentNotNull = propsPresent != null && propsPresent.stream().noneMatch(Objects::isNull);
        boolean isPropsNotPresentNotNull = propsNotPresent != null && propsNotPresent.stream().noneMatch(Objects::isNull);
        return isPropsPresentNotNull || isPropsNotPresentNotNull;
    }
}
