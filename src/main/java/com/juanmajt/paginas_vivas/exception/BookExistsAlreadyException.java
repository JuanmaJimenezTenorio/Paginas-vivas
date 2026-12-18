package com.juanmajt.paginas_vivas.exception;

public class BookExistsAlreadyException extends Exception {

    public BookExistsAlreadyException() {
        super("Book already exists");
    }

    public BookExistsAlreadyException(String message) {
        super(message);
    }
}
