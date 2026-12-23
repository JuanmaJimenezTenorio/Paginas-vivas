package com.juanmajt.paginas_vivas.exception;

public class PublisherExistsAlreadyException extends Exception {

    public PublisherExistsAlreadyException() {
        super("Publisher already exists");
    }

    public PublisherExistsAlreadyException(String message) {
        super(message);
    }
}
