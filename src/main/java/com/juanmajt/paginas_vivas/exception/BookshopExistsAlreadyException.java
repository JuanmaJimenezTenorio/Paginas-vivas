package com.juanmajt.paginas_vivas.exception;

public class BookshopExistsAlreadyException extends Exception {

    public BookshopExistsAlreadyException() {
        super("Bookshop already exists");
    }

    public BookshopExistsAlreadyException(String message) {
        super(message);
    }
}
