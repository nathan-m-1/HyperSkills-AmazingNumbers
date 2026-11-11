package numbers.controller;

import numbers.model.GameResults;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record GameResultsDto(Map<Long, List<Property>> numbers) {

    public static GameResultsDto fromDomain(GameResults result){
        return new GameResultsDto(
                result.numbers().entrySet().stream()
                        .collect(Collectors.toMap(
                                    Map.Entry::getKey,
                                entry -> entry.getValue().stream()
                                            .map(prop -> Property.valueOf(prop.name()))
                                            .toList(),
                                (existing, replacement) -> replacement,
                                LinkedHashMap::new
                                )
                        )
        );
    }

}
