package numbers.controller.dto;

import numbers.controller.Property;
import numbers.model.response.NumberProperties;
import numbers.model.response.NumberResponse;

import java.util.LinkedHashMap;
import java.util.Map;

public record NumberResponseDto(Long number, Map<Property, Boolean> properties) {

    public static NumberResponseDto fromDomain(NumberResponse.Completed res){

        Map<Property, Boolean> props = new LinkedHashMap<>();

        for(var entry: res.properties().entrySet()){
            props.put(Property.valueOf(entry.getKey().name()), entry.getValue());
        }

        return new NumberResponseDto(res.number(), props);
    }

}
