package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.domain.Book;
import com.juanmajt.paginas_vivas.exception.BookExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;



    @PostMapping("/books")
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) throws BookExistsAlreadyException {
        Book newBook = bookService.addBook(book);
        return new ResponseEntity<>(newBook, HttpStatus.CREATED);
    }

    @ExceptionHandler(BookExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handleBookExistsAlreadyException
            (BookExistsAlreadyException bookExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(bookExistsAlreadyException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentNotValidException
            (MethodArgumentNotValidException methodArgumentNotValidException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(400);
        errorDTO.setErrorMessage("Validation error");
        methodArgumentNotValidException.getBindingResult().getAllErrors().forEach(err ->
                errorDTO.getErrors().put(((FieldError) err).getField(), err.getDefaultMessage()));
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }
}
