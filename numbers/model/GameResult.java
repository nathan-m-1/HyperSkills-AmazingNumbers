package numbers.model;

import java.util.Map;

public record GameResult(Long number, Map<GameProperty, Boolean>  properties) {
}
