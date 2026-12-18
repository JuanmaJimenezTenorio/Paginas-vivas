package com.juanmajt.paginas_vivas.exception;

public class BookshopNotFoundException extends Exception {

    public BookshopNotFoundException() {
        super("Bookshop not found");
    }
}