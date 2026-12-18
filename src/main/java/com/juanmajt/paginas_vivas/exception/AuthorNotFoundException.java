package com.juanmajt.paginas_vivas.exception;

public class AuthorNotFoundException extends Exception {

    public AuthorNotFoundException() {
        super("Author not found");
    }
}