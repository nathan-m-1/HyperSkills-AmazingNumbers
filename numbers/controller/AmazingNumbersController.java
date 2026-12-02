package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.model.AmazingNumbersRequest;
import numbers.model.GameProperty;
import numbers.model.InvalidPropertiesException;
import numbers.model.NotNaturalNumberException;

import java.util.List;
import java.util.function.Supplier;

public class AmazingNumbersController {

    private final AmazingNumbersService service;

    public AmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<GameResultDto> amazingNumbers(long number){
        return execute(() -> GameResultDto.fromDomain(service.amazingNumbers(number)));
    }

    public Result<GameResultsDto> amazingNumbersWithRange(long number, int range){
        return execute(() -> GameResultsDto.fromDomain(service.amazingNumbersWithRange(number, range)));
    }

    public Result<GameResultsDto> amazingNumbersWithRangeAndProperties(long number, int range, List<Property> propsPresent, List<Property> propsNotPresent){
        List<GameProperty> gamePropsPresent = getGameProps(propsPresent);
        List<GameProperty> gamePropsNotPresent = getGameProps(propsNotPresent);
        var request = new AmazingNumbersRequest(number, range, gamePropsPresent, gamePropsNotPresent);
        return execute(() -> GameResultsDto.fromDomain(service.amazingNumbersWithRangeAndProperties(request)));
    }

    private List<GameProperty> getGameProps(List<Property> props) {
        return props.stream()
                .map(prop -> GameProperty.valueOf(prop.name()))
                .toList();
    }

    private <T> Result<T> execute(Supplier<T> action){
        try{
            return Result.ok(action.get());
        } catch(NotNaturalNumberException e){
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(InvalidPropertiesException e) {
            return Result.fail(ErrorCode.NOT_VALID_PROPERTIES, ErrorCode.NOT_VALID_PROPERTIES.format(e.getMessage()));
        } catch(Exception e){
            System.err.println("An unexpected error occurred:");
            e.printStackTrace(System.err);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }
}
