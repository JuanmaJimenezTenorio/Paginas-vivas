package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.dto.BookOutDTO;
import com.juanmajt.paginas_vivas.dto.UserInDTO;
import com.juanmajt.paginas_vivas.dto.UserOutDTO;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.exception.UserExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.UserNotFoundException;
import com.juanmajt.paginas_vivas.service.UserService;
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
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public ResponseEntity<List<UserOutDTO>> getAllUsers(
            @RequestParam(name = "minBooksPerMonth", required = false) Float booksPerMonth,
            @RequestParam(name = "banned", required = false) Boolean banned,
            @RequestParam(name = "minOnPropertyBooks", required = false) Integer onPropertyBooks) {
        List<UserOutDTO> users = userService.getAllUsers(booksPerMonth, banned, onPropertyBooks);
        return new ResponseEntity<>(users, HttpStatus.OK);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<UserOutDTO> getUserById(@PathVariable Long userId)
            throws UserNotFoundException {
        UserOutDTO user = userService.getUserById(userId);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping("/users")
    public ResponseEntity<UserOutDTO> addUser(@Valid @RequestBody UserInDTO userInDTO)
            throws UserExistsAlreadyException {
        UserOutDTO newUser = userService.addUser(userInDTO);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long userId) throws UserNotFoundException {
        userService.deleteUser(userId);
        return new  ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<UserOutDTO> updateUser(@PathVariable Long userId, @Valid @RequestBody UserInDTO userInDTO)
            throws UserNotFoundException, UserExistsAlreadyException {
        UserOutDTO updatedUser = userService.updateUser(userId, userInDTO);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }


    @GetMapping("/users/{userId}/books")
    public ResponseEntity<List<BookOutDTO>> getUserBooks(@PathVariable Long userId)
            throws UserNotFoundException {
        List<BookOutDTO> books = userService.getUserBooks(userId);
        return new ResponseEntity<>(books, HttpStatus.OK);
    }

    @PostMapping("/users/{userId}/books/{bookId}")
    public ResponseEntity<Void> addBookToUser(
            @PathVariable Long userId,
            @PathVariable Long bookId)
            throws UserNotFoundException, BookNotFoundException {
        userService.addBookToUser(userId, bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/users/{userId}/books/{bookId}")
    public ResponseEntity<Void> deleteBookFromUser(
            @PathVariable Long userId,
            @PathVariable Long bookId)
            throws UserNotFoundException, BookNotFoundException {
        userService.deleteBookFromUser(userId, bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }


    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleUserNotFoundException(UserNotFoundException ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(ex.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleBookNotFoundException(BookNotFoundException ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(ex.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handleUserExistsAlreadyException
            (UserExistsAlreadyException userExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(userExistsAlreadyException.getMessage());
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
