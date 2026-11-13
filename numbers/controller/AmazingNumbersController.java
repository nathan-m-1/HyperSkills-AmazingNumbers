package numbers.controller;

import numbers.application.AmazingNumbersService;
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

    public Result<Boolean> isEven(long number){
        return execute(() -> service.isEven(number));
    }

    public Result<Boolean> isDivisibleBySeven(long number){
        return execute(() -> service.isDivisibleBySeven(number));
    }

    public Result<Boolean> endsWithSeven(long number){
        return execute(() -> service.endsWithSeven(number));
    }

    public Result<Boolean> isDuckNumber(long number){
        return execute(() -> service.isDuckNumber(number));
    }

    public Result<Boolean> isPalindromic(long number){
        return execute(() -> service.isPalindromic(number));
    }

    public Result<GameResultDto> amazingNumbers(long number){
        return execute(() -> GameResultDto.fromDomain(service.amazingNumbers(number)));
    }

    public Result<GameResultsDto> amazingNumbersWithRange(long number, int range){
        return execute(() -> GameResultsDto.fromDomain(service.amazingNumbersWithRange(number, range)));
    }

    public Result<GameResultsDto> amazingNumbersWithRangeAndProperties(long number, int range, List<Property> properties){
        List<GameProperty> gameProperties = properties.stream()
                .map(prop -> GameProperty.valueOf(prop.name()))
                .toList();
        return execute(() -> GameResultsDto.fromDomain(service.amazingNumbersWithRangeAndProperties(number, range, gameProperties)));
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
