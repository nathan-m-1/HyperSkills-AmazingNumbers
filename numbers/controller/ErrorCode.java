package numbers.controller;

public enum ErrorCode {

    GENERAL_ERROR("Error general de la aplicacion"),
    INTERNAL_ERROR("An unexpected error occurred");

    private final String message;

    ErrorCode(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
