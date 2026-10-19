package numbers.controller;

import numbers.application.AmazingNumbersService;
import numbers.model.AmazingNumbersException;
import numbers.model.NotNaturalNumberException;

public class AmazingNumbersController {

    private final AmazingNumbersService service;

    public AmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<Boolean> isEven(int number){

        try{
            Boolean result = service.isEven(number);
            return Result.ok(result);
        } catch (NotNaturalNumberException e) {
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(AmazingNumbersException e) {
            return Result.fail(ErrorCode.GENERAL_ERROR, ErrorCode.GENERAL_ERROR.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }

    public Result<Boolean> isDivisibleBySeven(int number){
        try{
            Boolean result = service.isDivisibleBySeven(number);
            return Result.ok(result);
        } catch (NotNaturalNumberException e) {
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(AmazingNumbersException e) {
            return Result.fail(ErrorCode.GENERAL_ERROR, ErrorCode.GENERAL_ERROR.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }

    public Result<Boolean> endsWithSeven(int number){
        try {
            Boolean result = service.endsWithSeven(number);
            return Result.ok(result);
        } catch (NotNaturalNumberException e) {
            return Result.fail(ErrorCode.NOT_NATURAL_NUMBER, ErrorCode.NOT_NATURAL_NUMBER.getMessage());
        } catch(AmazingNumbersException e) {
            return Result.fail(ErrorCode.GENERAL_ERROR, ErrorCode.GENERAL_ERROR.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e);
            return Result.fail(ErrorCode.INTERNAL_ERROR, ErrorCode.INTERNAL_ERROR.getMessage());
        }
    }

    public Result<Boolean> isDuckNumber(int number){
        try{
            Boolean result = service.isDuckNumber(number);
            return Result.ok(result);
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
