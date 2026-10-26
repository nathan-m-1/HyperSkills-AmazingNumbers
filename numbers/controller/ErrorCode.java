package numbers.controller;

public enum ErrorCode {

    NOT_NATURAL_NUMBER("The first parameter should be a natural number or zero."),
    INTERNAL_ERROR("An unexpected error occurred");

    private final String message;

    ErrorCode(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
