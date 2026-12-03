package numbers.model.response;


import numbers.model.enums.GameProperty;

import java.util.Map;

public record NumberResponse(Long number, Map<GameProperty, Boolean>  properties) {
}
