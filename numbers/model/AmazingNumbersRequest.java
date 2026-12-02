package numbers.model;

import java.util.List;

public record AmazingNumbersRequest(long number, int range, List<GameProperty> propsPresent, List<GameProperty> propsNotPresent) {
}
