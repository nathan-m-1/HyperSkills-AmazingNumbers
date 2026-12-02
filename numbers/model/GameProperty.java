package numbers.model;

import java.util.*;

public enum GameProperty {
    EVEN, ODD, BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, SQUARE, SUNNY, JUMPING, HAPPY, SAD;

    private static final GameProperty[] VALUES = values();

    private static final Set<Set<GameProperty>> INVALID_PAIRS = Set.of(
            EnumSet.of(EVEN, ODD),
            EnumSet.of(DUCK, SPY),
            EnumSet.of(SUNNY, SQUARE),
            EnumSet.of(SAD, HAPPY)
    );

    public static Map<InvalidPropertyType, List<Set<GameProperty>>>  getInvalidPairs(List<GameProperty> propsPresent, List<GameProperty> propsNotPresent){

        if(propsPresent.isEmpty() && propsNotPresent.isEmpty()){
            return new HashMap<>();
        }

        Set<GameProperty> propsPresentSet = EnumSet.copyOf(propsPresent);
        Set<GameProperty> propsNotPresentSet = EnumSet.copyOf(propsNotPresent);

        List<Set<GameProperty>> propsPresentInvalid = INVALID_PAIRS.stream().filter(propsPresent::containsAll).toList();
        List<Set<GameProperty>> propsNotPresentInvalid = INVALID_PAIRS.stream().filter(propsPresent::containsAll).toList();
        List<Set<GameProperty>> oppositeProps = new ArrayList<>();

        for (GameProperty property : propsPresentSet) {
            if (propsNotPresentSet.contains(property)) {
                oppositeProps.add(EnumSet.of(property));
            }
        }

        return Map.of(
            InvalidPropertyType.PROPS_PRESENT_INVALID, propsPresentInvalid,
            InvalidPropertyType.PROPS_NOT_PRESENT_INVALID, propsNotPresentInvalid,
            InvalidPropertyType.OPPOSITE_PROPS, oppositeProps
        );
    }

    public static GameProperty fromOrdinal(int ordinal){
        return VALUES[ordinal];
    }
}
