package com.juanmajt.paginas_vivas.exception;

public class PublisherNotFoundException extends Exception {

    public PublisherNotFoundException() {
        super("Publisher not found");
    }

    public PublisherNotFoundException(String message) {
        super(message);
    }
}