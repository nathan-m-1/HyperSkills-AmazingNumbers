package numbers.model.exception;

import numbers.model.enums.GameProperty;
import numbers.model.enums.InvalidPropertyTypeGame;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class InvalidPropertiesException extends RuntimeException {

    private final Map<InvalidPropertyTypeGame, List<Set<GameProperty>>> invalidPairs;

    public  InvalidPropertiesException(Map<InvalidPropertyTypeGame, List<Set<GameProperty>>> invalidPairs){
        this.invalidPairs = Map.copyOf(invalidPairs);
    }

    public Map<InvalidPropertyTypeGame, List<Set<GameProperty>>> getInvalidPairs() {
        return invalidPairs;
    }
}
