package com.osmosai.api.exceptions;

public class ApiExecutionException extends FrameworkException{

    public ApiExecutionException(String message){
        super(message);
    }

    public ApiExecutionException(String message, Throwable cause){
        super(message, cause);
    }

}
