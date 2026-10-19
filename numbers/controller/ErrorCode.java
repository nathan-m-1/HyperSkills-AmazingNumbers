package numbers.controller;

public enum ErrorCode {

    NOT_NATURAL_NUMBER("This number is not natural!"),
    GENERAL_ERROR("General application error"),
    INTERNAL_ERROR("An unexpected error occurred");

    private final String message;

    ErrorCode(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
