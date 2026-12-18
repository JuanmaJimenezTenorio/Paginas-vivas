package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.domain.Bookshop;
import com.juanmajt.paginas_vivas.exception.BookshopExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.service.BookshopService;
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
public class BookshopController {

    @Autowired
    private BookshopService bookshopService;

    @PostMapping("/bookshops")
    public ResponseEntity<Bookshop> addBookshop(@Valid @RequestBody Bookshop bookshop) throws BookshopExistsAlreadyException {
        Bookshop newBookshop = bookshopService.addBookshop(bookshop);
        return new ResponseEntity<>(newBookshop, HttpStatus.CREATED);
    }

    @ExceptionHandler(BookshopExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handleBookshopExistsAlreadyException
            (BookshopExistsAlreadyException bookshopExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(bookshopExistsAlreadyException.getMessage());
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
