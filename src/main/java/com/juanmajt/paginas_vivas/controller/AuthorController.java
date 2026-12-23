package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.dto.AuthorInDTO;
import com.juanmajt.paginas_vivas.dto.AuthorOutDTO;
import com.juanmajt.paginas_vivas.exception.AuthorExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.AuthorHasBookException;
import com.juanmajt.paginas_vivas.exception.AuthorNotFoundException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;

@RestController
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping("/authors")
    public ResponseEntity<List<AuthorOutDTO>> getAllAuthors(
            @RequestParam(name = "alive", required = false) Boolean alive,
            @RequestParam(name = "minBookQuantity", required = false) Integer bookQuantity,
            @RequestParam(name = "minPagesPerBook", required = false) Float pagesPerBook) {
        List<AuthorOutDTO> authors = authorService.getAllAuthors(alive, bookQuantity, pagesPerBook);
        return new ResponseEntity<>(authors, HttpStatus.OK);
    }

    @GetMapping("/authors/{authorId}")
    public ResponseEntity<AuthorOutDTO> getAuthorById(@PathVariable Long authorId) throws AuthorNotFoundException {
        AuthorOutDTO author = authorService.getAuthorById(authorId);
        return new ResponseEntity<>(author, HttpStatus.OK);
    }

    @PostMapping("/authors")
    public ResponseEntity<AuthorOutDTO> addAuthor(@Valid @RequestBody AuthorInDTO authorInDTO)
            throws AuthorExistsAlreadyException {
        AuthorOutDTO newAuthor = authorService.addAuthor(authorInDTO);
        return new ResponseEntity<>(newAuthor, HttpStatus.CREATED);
    }

    @DeleteMapping("/authors/{authorId}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long authorId)
            throws AuthorNotFoundException, AuthorHasBookException {
        authorService.deleteAuthor(authorId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/authors/{authorId}")
    public ResponseEntity<AuthorOutDTO> updateAuthor(
            @PathVariable Long authorId, @Valid @RequestBody AuthorInDTO authorInDTO)
            throws AuthorNotFoundException, AuthorExistsAlreadyException {
        AuthorOutDTO updatedAuthor = authorService.updateAuthor(authorId, authorInDTO);
        return new ResponseEntity<>(updatedAuthor, HttpStatus.OK);
    }


    @ExceptionHandler(AuthorExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handleAuthorExistsAlreadyException
            (AuthorExistsAlreadyException authorExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(authorExistsAlreadyException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleAuthorNotFoundException
            (AuthorNotFoundException authorNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(authorNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AuthorHasBookException.class)
    public ResponseEntity<ErrorDTO> handleAuthorHasBooksException
            (AuthorHasBookException ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(ex.getMessage());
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

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorDTO> handleMethodArgumentTypeMismatchException
            (MethodArgumentTypeMismatchException ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(400);
        errorDTO.setErrorMessage("Invalid parameter: " + ex.getName());
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleGenericException(Exception ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(500);
        errorDTO.setErrorMessage("Internal server error");
        return new ResponseEntity<>(errorDTO, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
