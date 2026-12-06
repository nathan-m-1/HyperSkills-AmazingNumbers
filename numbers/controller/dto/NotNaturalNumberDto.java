package numbers.controller.dto;

import numbers.model.response.GameError;

public record NotNaturalNumberDto(long number) {

    public static NotNaturalNumberDto fromDomain(GameError.NotNaturalNumber error){
        return new NotNaturalNumberDto(error.number());
    }
}
