package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.domain.User;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.exception.UserExistsAlreadyException;
import com.juanmajt.paginas_vivas.service.UserService;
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
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping("/users")
    public ResponseEntity<User> addUser(@Valid @RequestBody User user) throws UserExistsAlreadyException {
        User newUser = userService.addUser(user);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED);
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
}
