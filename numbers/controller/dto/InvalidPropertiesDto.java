package numbers.controller.dto;

import numbers.controller.InvalidPropertyType;
import numbers.controller.Property;
import numbers.model.response.GameError;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public record InvalidPropertiesDto(Map<InvalidPropertyType, List<Set<Property>>> invalidPairs) {

    public static InvalidPropertiesDto fromDomain(GameError.InvalidProperties error){
        var invalidPairs = new LinkedHashMap<InvalidPropertyType, List<Set<Property>>>();

        for(var entry: error.invalidPairs().entrySet()){
            List<Set<Property>> propsList = entry.getValue().stream()
                    .map(set -> set.stream()
                            .map(prop -> Property.valueOf(prop.name()))
                            .collect(Collectors.toSet())

                    ).toList();

            invalidPairs.put(InvalidPropertyType.valueOf(entry.getKey().name()), propsList);
        }

        return new InvalidPropertiesDto(invalidPairs);
    }
}
