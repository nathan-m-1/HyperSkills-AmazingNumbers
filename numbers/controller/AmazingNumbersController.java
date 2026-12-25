package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.controller.dto.ErrorDto;
import numbers.controller.dto.NumberResponseDto;
import numbers.controller.dto.NumbersResponseDto;
import numbers.model.enums.GameProperty;
import numbers.model.request.NumbersRequest;
import numbers.model.response.GameError;
import numbers.model.response.NumberResponse;
import numbers.model.response.NumbersResponse;

import java.util.List;

public class AmazingNumbersController {

    private final AmazingNumbersService service;

    public AmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<NumberResponseDto, ErrorDto> amazingNumbers(long number){
        NumberResponse response = service.amazingNumbers(number);
        return switch (response) {
            case NumberResponse.Completed ok -> Result.ok(NumberResponseDto.fromDomain(ok));
            case GameError err -> fail(err);
        };
    }

    public Result<NumbersResponseDto, ErrorDto> amazingNumbersWithRange(long number, int range){
        NumbersResponse response = service.amazingNumbersWithRange(number, range);
        return switch (response) {
            case NumbersResponse.Completed ok -> Result.ok(NumbersResponseDto.fromDomain(ok));
            case GameError err -> fail(err);
        };
    }

    public Result<NumbersResponseDto, ErrorDto> amazingNumbersWithRangeAndProperties(long number, int range, List<Property> propsPresent, List<Property> propsNotPresent){
        List<GameProperty> gamePropsPresent = getGameProps(propsPresent);
        List<GameProperty> gamePropsNotPresent = getGameProps(propsNotPresent);
        var request = new NumbersRequest(number, range, gamePropsPresent, gamePropsNotPresent);
        NumbersResponse response = service.amazingNumbersWithRangeAndProperties(request);
        return switch (response) {
            case NumbersResponse.Completed ok -> Result.ok(NumbersResponseDto.fromDomain(ok));
            case GameError err -> fail(err);
        };
    }

    private <T> Result<T, ErrorDto> fail(GameError error){
        return switch (error){
            case GameError.NotNaturalNumber err -> Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage(), ErrorDto.NotNaturalNumberDto.fromDomain(err));
            case GameError.InvalidProperties err -> Result.fail(ErrorCode.INVALID_PROPERTIES, ErrorCode.INVALID_PROPERTIES.getMessage(), ErrorDto.InvalidPropertiesDto.fromDomain(err));
        };
    }

    private List<GameProperty> getGameProps(List<Property> props) {
        return props.stream()
                .map(prop -> GameProperty.valueOf(prop.name()))
                .toList();
    }
}
