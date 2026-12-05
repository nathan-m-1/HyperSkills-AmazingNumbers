package numbers.model.response;

import numbers.model.enums.GameProperty;

import java.util.Map;

public sealed interface NumberResponse
        permits NumberResponse.Completed,
                GameError {

    record Completed(Long number, Map<GameProperty, Boolean> properties) implements NumberResponse {}

}
