package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.domain.Author;
import com.juanmajt.paginas_vivas.exception.AuthorExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.service.AuthorService;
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
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    // TODO GETALL Y GetById

    @PostMapping("/authors")
    public ResponseEntity<Author> addAuthor(@Valid @RequestBody Author author) throws AuthorExistsAlreadyException {
        Author newAuthor = authorService.addAuthor(author);
        return new ResponseEntity<>(newAuthor, HttpStatus.CREATED);
    }


    @ExceptionHandler(AuthorExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handleAuthorExistsAlreadyException
            (AuthorExistsAlreadyException authorExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(authorExistsAlreadyException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentNotValidException
            (MethodArgumentNotValidException methodArgumentNotValidException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(400);
        errorDTO.setErrorMessage("Validation error");
        methodArgumentNotValidException.getBindingResult().getAllErrors().forEach((error) -> {
            errorDTO.getErrors().put(((FieldError) error).getField(), error.getDefaultMessage());
        });
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }
}
