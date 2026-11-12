package numbers.controller;

public enum ErrorCode {

    NOT_NATURAL_NUMBER("The first parameter should be a natural number or zero."),
    NOT_VALID_PROPERTIES("The request contains mutually exclusive properties: [%S] %n There are no numbers with these properties."),
    INTERNAL_ERROR("An unexpected error occurred");

    private final String message;

    ErrorCode(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }

    public String format(Object... args){
        return String.format(message, args);
    }
}
