package numbers.model.response;

import numbers.model.enums.GameProperty;
import numbers.model.enums.InvalidPropertyTypeGame;

import java.util.List;
import java.util.Map;
import java.util.Set;

public sealed interface GameError extends NumberResponse, NumbersResponse
        permits GameError.NotNaturalNumber,
                GameError.InvalidProperties{

    record NotNaturalNumber(long number) implements GameError{}

    record InvalidProperties(Map<InvalidPropertyTypeGame, List<Set<GameProperty>>> invalidPairs) implements GameError {}
}
