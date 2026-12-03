package numbers.controller;

import numbers.model.response.NumbersResponse;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public record NumbersResponseDto(Map<Long, List<Property>> numbers) {

    public static NumbersResponseDto fromDomain(NumbersResponse res){

        Map<Long, List<Property>> numbers = new LinkedHashMap<>();

        for(var entry: res.numbers().entrySet()){

            List<Property> props = entry.getValue().stream()
                    .map(prop -> Property.valueOf(prop.name()))
                    .toList();
            numbers.put(entry.getKey(), props);
        }

        return new NumbersResponseDto(numbers);
    }

}
