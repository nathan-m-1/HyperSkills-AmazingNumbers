package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.model.AmazingNumbersException;

public class ConsoleAmazingNumbersController {

    private final AmazingNumbersService service;

    public ConsoleAmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<Boolean> isEven(int number){

        try{
            Boolean result = service.isEven(number);
            return Result.ok(result);
        } catch(AmazingNumbersException e) {
            return Result.fail(ErrorCode.GENERAL_ERROR, e.getMessage());
        }
    }

    public Result<Boolean> isDivisibleBySeven(int number){
        try{
            Boolean result = service.isDivisibleBySeven(number);
            return Result.ok(result);
        } catch(AmazingNumbersException e){
            return Result.fail(ErrorCode.GENERAL_ERROR, e.getMessage());
        }
    }

}
