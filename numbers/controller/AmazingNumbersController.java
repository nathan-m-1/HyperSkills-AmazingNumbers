package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.model.AmazingNumbersException;
import numbers.model.NotNaturalNumberException;

import java.util.function.Supplier;

public class AmazingNumbersController {

    private final AmazingNumbersService service;

    public AmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<Boolean> isEven(int number){
        return execute(() -> service.isEven(number));
    }

    public Result<Boolean> isDivisibleBySeven(int number){
        return execute(() -> service.isDivisibleBySeven(number));
    }

    public Result<Boolean> endsWithSeven(int number){
        return execute(() -> service.endsWithSeven(number));
    }

    public Result<Boolean> isDuckNumber(int number){
        return execute(() -> service.isDuckNumber(number));
    }

    private <T> Result<T> execute(Supplier<T> action){
        try{
            return Result.ok(action.get());
        } catch(NotNaturalNumberException e){
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(AmazingNumbersException e){
            return Result.fail(ErrorCode.GENERAL_ERROR, ErrorCode.GENERAL_ERROR.getMessage());
        } catch(Exception e){
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }
}
