package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.dto.BookInDTO;
import com.juanmajt.paginas_vivas.dto.BookOutDTO;
import com.juanmajt.paginas_vivas.exception.*;
import com.juanmajt.paginas_vivas.service.BookService;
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
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/books")
    public ResponseEntity<List<BookOutDTO>> getAllBooks(
            @RequestParam(name = "minRate", required = false) Float rate,
            @RequestParam(name = "isNew", required = false) Boolean isNew,
            @RequestParam(name = "minPageNumber", required = false) Integer pageNumber) {
        List<BookOutDTO> books = bookService.getAllBooks(rate, isNew, pageNumber);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("/books/{bookId}")
    public ResponseEntity<BookOutDTO> getBookById(@PathVariable Long bookId) throws BookNotFoundException {
        BookOutDTO book = bookService.getBookById(bookId);
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    @GetMapping("/authors/{authorId}/books")
    public ResponseEntity<List<BookOutDTO>> getBooksByAuthor(
            @PathVariable Long authorId,
            @RequestParam(name = "minRate", required = false) Float rate,
            @RequestParam(name = "isNew", required = false) Boolean isNew)
            throws AuthorNotFoundException {
        List<BookOutDTO> books = bookService.getBooksByAuthor(authorId, rate, isNew);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @GetMapping("/publishers/{publisherId}/books")
    public ResponseEntity<List<BookOutDTO>> getBooksByPublisher(
            @PathVariable Long publisherId,
            @RequestParam(name = "minRate", required = false) Float rate,
            @RequestParam(name = "isNew", required = false) Boolean isNew)
            throws PublisherNotFoundException {
        List<BookOutDTO> books = bookService.getBooksByPublisher(publisherId, rate, isNew);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @PostMapping("/books")
    public ResponseEntity<BookOutDTO> addBook(@Valid @RequestBody BookInDTO bookInDTO)
            throws BookExistsAlreadyException, AuthorNotFoundException, PublisherNotFoundException {
        BookOutDTO newBook = bookService.addBook(bookInDTO);
        return new ResponseEntity<>(newBook, HttpStatus.CREATED);
    }

    @DeleteMapping("/books/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId) throws BookNotFoundException {
        bookService.deleteBook(bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/books/{bookId}")
    public ResponseEntity<BookOutDTO> updateBook(
            @PathVariable Long bookId, @Valid @RequestBody BookInDTO bookInDTO) throws BookNotFoundException,
            BookExistsAlreadyException, AuthorNotFoundException, PublisherNotFoundException {
        BookOutDTO updatedBook = bookService.updateBook(bookId, bookInDTO);
        return new ResponseEntity<>(updatedBook, HttpStatus.OK);
    }


    @ExceptionHandler(BookExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handleBookExistsAlreadyException
            (BookExistsAlreadyException bookExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(bookExistsAlreadyException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleBookNotFoundException
            (BookNotFoundException bookNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(bookNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(AuthorNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleAuthorNotFoundException
            (AuthorNotFoundException authorNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(authorNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PublisherNotFoundException.class)
    public ResponseEntity<ErrorDTO> handlePublisherNotFoundException
            (PublisherNotFoundException publisherNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(publisherNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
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
