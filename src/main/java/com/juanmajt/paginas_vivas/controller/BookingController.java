package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.dto.BookingInDTO;
import com.juanmajt.paginas_vivas.dto.BookingOutDTO;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.BookshopNotFoundException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.exception.UserNotFoundException;
import com.juanmajt.paginas_vivas.service.BookingService;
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
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping("/bookings")
    public ResponseEntity<BookingOutDTO> addBooking(@Valid @RequestBody BookingInDTO bookingInDTO)
            throws UserNotFoundException, BookshopNotFoundException, BookNotFoundException {
        BookingOutDTO newBooking = bookingService.addBooking(bookingInDTO);
        return new ResponseEntity<>(newBooking, HttpStatus.CREATED);
    }



    @ExceptionHandler({UserNotFoundException.class, BookshopNotFoundException.class, BookNotFoundException.class})
    public ResponseEntity<ErrorDTO> handleNotFound(Exception ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(ex.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorDTO> handleValidation(MethodArgumentNotValidException ex) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(400);
        errorDTO.setErrorMessage("Validation error");
        ex.getBindingResult().getAllErrors().forEach(err -> {
            if (err instanceof FieldError fieldError) {
                errorDTO.getErrors().put(fieldError.getField(), fieldError.getDefaultMessage());
            } else {
                errorDTO.getErrors().put(err.getObjectName(), err.getDefaultMessage());
            }
        });
        return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
    }


}

