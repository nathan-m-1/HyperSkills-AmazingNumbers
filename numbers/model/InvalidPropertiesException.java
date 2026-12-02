package numbers.model;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class InvalidPropertiesException extends RuntimeException {

    private final Map<InvalidPropertyType, List<Set<GameProperty>>> invalidPairs;

    public  InvalidPropertiesException(Map<InvalidPropertyType, List<Set<GameProperty>>> invalidPairs){
        this.invalidPairs = Map.copyOf(invalidPairs);
    }

    public Map<InvalidPropertyType, List<Set<GameProperty>>> getInvalidPairs() {
        return invalidPairs;
    }
}
