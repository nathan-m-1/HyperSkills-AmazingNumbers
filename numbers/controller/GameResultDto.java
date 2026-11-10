package numbers.controller;

import numbers.model.GameProperty;
import numbers.model.GameResult;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public record  GameResultDto(Long number, Map<Property, Boolean> properties) {

    public static GameResultDto fromDomain(GameResult result){
        return new GameResultDto(
                result.number(),
                result.properties().entrySet().stream()
                        .collect(Collectors.toMap(
                                entry -> Property.valueOf(entry.getKey().name()),
                                Map.Entry::getValue
                                )
                        )

        );
    }

}
