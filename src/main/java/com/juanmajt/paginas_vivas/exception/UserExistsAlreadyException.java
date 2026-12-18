package com.juanmajt.paginas_vivas.exception;

public class UserExistsAlreadyException extends Exception {

    public UserExistsAlreadyException() {
        super("User already exists");
    }

    public UserExistsAlreadyException(String message) {
        super(message);
    }
}
