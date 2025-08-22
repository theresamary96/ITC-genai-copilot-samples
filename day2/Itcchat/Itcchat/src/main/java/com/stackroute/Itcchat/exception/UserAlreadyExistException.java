package com.stackroute.Itcchat.exception;

public class UserAlreadyExistException extends Exception{
    private static final long serialVersionUID = 1L;

    public UserAlreadyExistException(String message) {
        super(message);
    }

    public UserAlreadyExistException(String message, Throwable cause) {
        super(message, cause);
    }
}
