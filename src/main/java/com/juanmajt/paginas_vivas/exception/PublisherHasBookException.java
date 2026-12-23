package com.juanmajt.paginas_vivas.exception;

public class PublisherHasBookException extends Exception {
    public PublisherHasBookException() {
        super("Cannot delete publisher because it has associated books");
    }

    public PublisherHasBookException(String message) {
        super(message);
    }
}