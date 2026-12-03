package numbers.model.enums;

import numbers.model.enums.InvalidPropertyTypeGame;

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

    public static Map<InvalidPropertyTypeGame, List<Set<GameProperty>>>  getInvalidPairs(List<GameProperty> propsPresent, List<GameProperty> propsNotPresent){

        if(propsPresent.isEmpty() && propsNotPresent.isEmpty()){
            return new HashMap<>();
        }

        Set<GameProperty> propsPresentSet = propsPresent.isEmpty() ? Set.of() : EnumSet.copyOf(propsPresent);
        Set<GameProperty> propsNotPresentSet = propsNotPresent.isEmpty() ? Set.of() : EnumSet.copyOf(propsNotPresent);

        List<Set<GameProperty>> propsPresentInvalid = INVALID_PAIRS.stream().filter(propsPresentSet::containsAll).toList();
        List<Set<GameProperty>> propsNotPresentInvalid = INVALID_PAIRS.stream().filter(propsNotPresentSet::containsAll).toList();
        List<Set<GameProperty>> oppositeProps = new ArrayList<>();

        for (GameProperty property : propsPresentSet) {
            if (propsNotPresentSet.contains(property)) {
                oppositeProps.add(EnumSet.of(property));
            }
        }

        if(propsPresentInvalid.isEmpty() && propsNotPresentInvalid.isEmpty() && oppositeProps.isEmpty()){
            return Map.of();
        }

        return Map.of(
            InvalidPropertyTypeGame.PROPS_PRESENT_INVALID, propsPresentInvalid,
            InvalidPropertyTypeGame.PROPS_NOT_PRESENT_INVALID, propsNotPresentInvalid,
            InvalidPropertyTypeGame.OPPOSITE_PROPS, oppositeProps
        );
    }

    public static GameProperty fromOrdinal(int ordinal){
        return VALUES[ordinal];
    }
}
