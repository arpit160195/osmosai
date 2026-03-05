package com.osmosai.api.exceptions;

public class AuthException extends FrameworkException{

    public AuthException(String message){
        super(message);
    }

    public AuthException(String message, Throwable cause){
        super(message, cause);
    }

}
