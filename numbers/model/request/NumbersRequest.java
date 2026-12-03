package numbers.model.request;

import numbers.model.enums.GameProperty;

import java.util.List;

public record NumbersRequest(long number, int range, List<GameProperty> propsPresent, List<GameProperty> propsNotPresent) {
}
