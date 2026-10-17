package numbers.controller;

public enum ErrorCode {

    GENERAL_ERROR("Error general de la aplicacion");

    private final String message;

    ErrorCode(String message){
        this.message = message;
    }

    public String getMessage(){
        return message;
    }
}
