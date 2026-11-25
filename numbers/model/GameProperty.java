package numbers.model;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public enum GameProperty {
    BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, SQUARE, SUNNY, JUMPING, EVEN, ODD;

    private static final GameProperty[] VALUES = values();

    private static final Set<Set<GameProperty>> INVALID_PAIRS = Set.of(
            EnumSet.of(EVEN, ODD),
            EnumSet.of(DUCK, SPY),
            EnumSet.of(SUNNY, SQUARE)
    );

    public static boolean areInvalidPairs(List<GameProperty> props){

        if(props.isEmpty()){
            return false;
        }

        Set<GameProperty> propertySet = EnumSet.copyOf(props);

        return INVALID_PAIRS.stream()
                .anyMatch(propertySet::containsAll);
    }

    public static GameProperty fromOrdinal(int ordinal){
        return VALUES[ordinal];
    }
}
