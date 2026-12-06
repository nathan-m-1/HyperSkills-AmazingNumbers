package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.controller.dto.NotNaturalNumberDto;
import numbers.controller.dto.NumberResponseDto;
import numbers.model.enums.GameProperty;
import numbers.model.exception.InvalidPropertiesException;
import numbers.model.exception.NotNaturalNumberException;
import numbers.model.request.NumbersRequest;
import numbers.model.response.GameError;
import numbers.model.response.NumberResponse;

import java.util.List;
import java.util.function.Supplier;

public class AmazingNumbersController {

    private final AmazingNumbersService service;

    public AmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<NumberResponseDto, NotNaturalNumberDto> amazingNumbers(long number){
        NumberResponse response = service.amazingNumbers(number);
        return switch (response) {
            case NumberResponse.Completed ok -> Result.ok(NumberResponseDto.fromDomain(ok));
            case GameError e -> Result.fail();
        };
    }

    public Result<NumbersResponseDto> amazingNumbersWithRange(long number, int range){
        GameResponse.NumbersCompleted res = (GameResponse.NumbersCompleted) service.amazingNumbersWithRange(number, range);
        return execute(() -> NumbersResponseDto.fromDomain(res.response()));
    }

    public Result<NumbersResponseDto> amazingNumbersWithRangeAndProperties(long number, int range, List<Property> propsPresent, List<Property> propsNotPresent){
        List<GameProperty> gamePropsPresent = getGameProps(propsPresent);
        List<GameProperty> gamePropsNotPresent = getGameProps(propsNotPresent);
        var request = new NumbersRequest(number, range, gamePropsPresent, gamePropsNotPresent);
        return execute(() -> NumbersResponseDto.fromDomain(service.amazingNumbersWithRangeAndProperties(request)));
    }

    private Result<NumbersResponseDto, InvalidPropertiesDto> traslate(GameResponse response){

            return switch (response) {
                case GameResponse.NumberCompleted res -> Result.ok(res.response());
            };

    }

    private <T> Result<T> execute2(Supplier<T> action){
        try{
            return Result.ok(action.get());
        } catch(NotNaturalNumberException e){
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage(), null);
        } catch(InvalidPropertiesException e) {
            return Result.fail(ErrorCode.NOT_VALID_PROPERTIES, ErrorCode.NOT_VALID_PROPERTIES.format(e.getMessage()), e.getInvalidPairs());
        } catch(Exception e){
            System.err.println("An unexpected error occurred:");
            e.printStackTrace(System.err);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage(), null);
        }
    }

    private List<GameProperty> getGameProps(List<Property> props) {
        return props.stream()
                .map(prop -> GameProperty.valueOf(prop.name()))
                .toList();
    }
}
