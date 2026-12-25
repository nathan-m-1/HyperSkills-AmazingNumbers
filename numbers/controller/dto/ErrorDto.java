package numbers.controller.dto;

import numbers.controller.InvalidPropertyType;
import numbers.controller.Property;
import numbers.model.response.GameError;

import java.util.*;
import java.util.stream.Collectors;

public sealed interface ErrorDto permits ErrorDto.InvalidPropertiesDto, ErrorDto.NotNaturalNumberDto {

    record NotNaturalNumberDto(long number) implements ErrorDto {

        public static NotNaturalNumberDto fromDomain(GameError.NotNaturalNumber error){
            return new NotNaturalNumberDto(error.number());
        }
    }

    record InvalidPropertiesDto(Map<InvalidPropertyType, List<LinkedHashSet<Property>>> invalidPairs) implements ErrorDto {

        public static InvalidPropertiesDto fromDomain(GameError.InvalidProperties error){
            var invalidPairs = new LinkedHashMap<InvalidPropertyType, List<LinkedHashSet<Property>>>();

            for(var entry: error.invalidPairs().entrySet()){
                List<LinkedHashSet<Property>> propsList;
                propsList = entry.getValue().stream()
                        .map(set -> set.stream()
                                .map(prop -> Property.valueOf(prop.name()))
                                .collect(Collectors.toCollection(LinkedHashSet::new))

                        ).toList();

                invalidPairs.put(InvalidPropertyType.valueOf(entry.getKey().name()), propsList);
            }

            return new InvalidPropertiesDto(invalidPairs);
        }
    }

}
