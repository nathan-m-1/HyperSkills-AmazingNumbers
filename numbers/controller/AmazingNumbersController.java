package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.model.GameResult;
import numbers.model.NotNaturalNumberException;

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

    private Result<GameResultDto> revealAmazingNumbers(long number){
        try{
            GameResult gameResult = service.revealAmazingNumbers(number);
            return Result.ok(GameResultDto.fromDomain(gameResult));
        } catch(NotNaturalNumberException e){
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(Exception e){
            System.err.println("An unexpected error occurred:");
            e.printStackTrace(System.err);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }

    private <T> Result<T> execute(Supplier<T> action){
        try{
            return Result.ok(action.get());
        } catch(NotNaturalNumberException e){
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(Exception e){
            System.err.println("An unexpected error occurred:");
            e.printStackTrace(System.err);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }
}
