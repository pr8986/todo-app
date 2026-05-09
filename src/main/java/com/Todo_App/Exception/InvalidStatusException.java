package com.Todo_App.Exception;

public class InvalidStatusException extends RuntimeException {
    public InvalidStatusException(String message){
        super(message);
    }
}
