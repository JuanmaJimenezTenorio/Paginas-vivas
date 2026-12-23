package com.juanmajt.paginas_vivas.exception;

public class AuthorHasBookException extends Exception {
    public AuthorHasBookException() {
        super("Cannot delete author because he or she has associated books");
    }

    public AuthorHasBookException(String message) {
        super(message);
    }
}