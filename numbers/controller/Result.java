package numbers.controller;

import java.util.Objects;

public final class Result<T> {

    private final T value;
    private final ErrorCode errorCode;
    private final String errorMessage;

    private Result(T value, ErrorCode errorCode, String errorMessage){
        this.value = value;
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    public static <T> Result<T> ok(T value){
        return new Result<>(Objects.requireNonNull(value), null, null);
    }

    public static <T> Result<T> fail(ErrorCode errorCode, String errorMessage, T value) {
        return new Result<>(
                value,
                Objects.requireNonNull(errorCode),
                Objects.requireNonNull(errorMessage)
        );
    }

    public T orElseThrow(){
        if(errorCode != null){
            throw new RuntimeException(errorMessage);
        }

        return value;
    }

    public boolean isSuccess(){
        return errorCode == null;
    }

    public T getValue(){
        return value;
    }

    public ErrorCode getErrorCode(){
        return errorCode;
    }

    public String getErrorMessage(){
        return errorMessage;
    }
}
