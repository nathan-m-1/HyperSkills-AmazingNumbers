package numbers.model.response;


import numbers.model.enums.GameProperty;

import java.util.List;
import java.util.Map;

public record NumbersResponse(Map<Long, List<GameProperty>> numbers) {
}
