package numbers.model.response;


import numbers.model.enums.GameProperty;

import java.util.List;
import java.util.Map;

public sealed interface NumbersResponse
        permits NumbersResponse.Completed,
                GameError {

    record Completed(Map<Long, List<GameProperty>> numbers) implements NumbersResponse{}
}
