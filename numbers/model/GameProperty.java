package numbers.model;

import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public enum GameProperty {
    BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, EVEN, ODD, SUNNY, SQUARE, JUMPING;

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
}
