package com.juanmajt.paginas_vivas.exception;

public class ReviewNotFoundException extends Exception {

    public ReviewNotFoundException() {
        super("Review not found");
    }

    public ReviewNotFoundException(String message) {
        super(message);
    }
}