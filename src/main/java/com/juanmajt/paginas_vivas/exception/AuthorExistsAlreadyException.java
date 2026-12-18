package com.juanmajt.paginas_vivas.exception;

public class AuthorExistsAlreadyException extends Exception {

    public AuthorExistsAlreadyException() {
        super("Author already exists");
    }

    public AuthorExistsAlreadyException(String message) {
        super(message);
    }
}
