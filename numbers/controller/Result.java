package numbers.controller;

import java.util.Objects;

public record Result<T, E>(T data, E error, ErrorCode errorCode, String errorMessage) {

    public static <T, E> Result<T, E> ok(T data){
        return new Result<>(data, null, null, null);
    }

    public static <T, E> Result<T, E> fail(ErrorCode errorCode, String errorMessage, E error) {
        return new Result<>(
                null,
                error,
                Objects.requireNonNull(errorCode),
                Objects.requireNonNull(errorMessage)
        );
    }

    public boolean isSuccess(){
        return errorCode == null;
    }
}
