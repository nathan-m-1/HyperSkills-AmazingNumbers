package numbers.controller;

import numbers.application.AmazingNumbersService;

public class ConsoleAmazingNumbersController {

    private final AmazingNumbersService service;

    public ConsoleAmazingNumbersController(AmazingNumbersService service){
        this.service = service;
    }

    public Result<Boolean> isDivisibleBySeven(int number){
        Boolean result = service.isDivisibleBySeven(number);
        return Result.ok(result);
    }
}
