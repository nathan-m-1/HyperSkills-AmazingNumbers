package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.model.AmazingNumbersException;

public class AmazingNumbersController {

    private final AmazingNumbersService service;

    public AmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<Boolean> isEven(int number){

        try{
            Boolean result = service.isEven(number);
            return Result.ok(result);
        } catch(AmazingNumbersException e) {
            return Result.fail(ErrorCode.GENERAL_ERROR, e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, e.getMessage());
        }
    }

    public Result<Boolean> isDivisibleBySeven(int number){
        try{
            Boolean result = service.isDivisibleBySeven(number);
            return Result.ok(result);
        } catch(AmazingNumbersException e){
            return Result.fail(ErrorCode.GENERAL_ERROR, e.getMessage());
        } catch (Exception e){
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, e.getMessage());
        }
    }

    public Result<Boolean> endsWithSeven(int number){
        try {
            Boolean result = service.endsWithSeven(number);
            return Result.ok(result);
        } catch(AmazingNumbersException e){
            return Result.fail(ErrorCode.GENERAL_ERROR, e.getMessage());
        } catch(Exception e){
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, e.getMessage());
        }
    }

}
