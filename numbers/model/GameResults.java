package numbers.model;

import java.util.List;
import java.util.Map;

public record GameResults(Map<Long, List<GameProperty>> numbers) {
}
