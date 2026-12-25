package numbers.model.enums;

import java.util.*;
import java.util.stream.Collectors;

public enum GameProperty {
    EVEN, ODD, BUZZ, DUCK, PALINDROMIC, GAPFUL, SPY, SQUARE, SUNNY, JUMPING, HAPPY, SAD;

    private static final GameProperty[] VALUES = values();

    private static final Set<Set<GameProperty>> INVALID_PAIRS = Set.of(
            EnumSet.of(EVEN, ODD),
            EnumSet.of(DUCK, SPY),
            EnumSet.of(SUNNY, SQUARE),
            EnumSet.of(SAD, HAPPY)
    );

    public static Optional<Map<InvalidPropertyTypeGame, List<Set<GameProperty>>>>  getInvalidPairs(List<GameProperty> propsPresent, List<GameProperty> propsNotPresent){

        if(propsPresent.isEmpty() && propsNotPresent.isEmpty()){
            return Optional.empty();
        }

        Set<GameProperty> propsPresentSet = new LinkedHashSet<>(propsPresent);
        Set<GameProperty> propsNotPresentSet = new LinkedHashSet<>(propsNotPresent);

        removeValidPropsNotPresent(propsNotPresentSet);

        List<Set<GameProperty>> propsPresentInvalid = getInvalidPairs(new LinkedHashSet<>(propsPresent));
        List<Set<GameProperty>> propsNotPresentInvalid = getInvalidPairs(propsNotPresentSet);
        List<Set<GameProperty>> oppositeProps = getInvalidOppositeProps(propsPresentSet, propsNotPresentSet);

        if(propsPresentInvalid.isEmpty() && propsNotPresentInvalid.isEmpty() && oppositeProps.isEmpty()){
            return Optional.empty();
        }

        Map<InvalidPropertyTypeGame, List<Set<GameProperty>>> invalidProps = new EnumMap<>(InvalidPropertyTypeGame.class);

        if(!propsPresentInvalid.isEmpty()) {invalidProps.put(InvalidPropertyTypeGame.PROPS_PRESENT_INVALID, propsPresentInvalid);}
        if(!propsNotPresentInvalid.isEmpty()) {invalidProps.put(InvalidPropertyTypeGame.PROPS_NOT_PRESENT_INVALID, propsNotPresentInvalid);}
        if(!oppositeProps.isEmpty()) {invalidProps.put(InvalidPropertyTypeGame.OPPOSITE_PROPS, oppositeProps);}

        return Optional.of(invalidProps);
    }

    private static void removeValidPropsNotPresent(Set<GameProperty> propsNotPresentSet) {
        Set<GameProperty> validPropsNotPresent = Set.of(GameProperty.SUNNY, GameProperty.SQUARE);
        if(propsNotPresentSet.containsAll(validPropsNotPresent)) {
            propsNotPresentSet.removeAll(validPropsNotPresent);
        }
    }

    private static List<Set<GameProperty>> getInvalidPairs(Set<GameProperty> props) {
        List<Set<GameProperty>> propsPresentInvalid = new ArrayList<>();
        for(var pair : INVALID_PAIRS){
            if(props.containsAll(pair)){
                Set<GameProperty> set = props.stream()
                        .filter(pair::contains)
                        .collect(Collectors.toCollection(LinkedHashSet::new));
                propsPresentInvalid.add(set);
            }
        }
        return propsPresentInvalid;
    }

    private static List<Set<GameProperty>> getInvalidOppositeProps(Set<GameProperty> propsPresentSet, Set<GameProperty> propsNotPresentSet) {
        List<Set<GameProperty>> oppositeProps = new ArrayList<>();
        for (GameProperty property : propsPresentSet) {
            if (propsNotPresentSet.contains(property)) {
                oppositeProps.add(EnumSet.of(property));
            }
        }
        return oppositeProps;
    }

    public static GameProperty fromOrdinal(int ordinal){
        return VALUES[ordinal];
    }
}
