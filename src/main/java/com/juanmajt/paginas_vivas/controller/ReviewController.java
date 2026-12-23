package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.dto.ReviewInDTO;
import com.juanmajt.paginas_vivas.dto.ReviewOutDTO;
import com.juanmajt.paginas_vivas.exception.BookNotFoundException;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.exception.ReviewNotFoundException;
import com.juanmajt.paginas_vivas.exception.UserNotFoundException;
import com.juanmajt.paginas_vivas.service.ReviewService;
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
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/reviews")
    public ResponseEntity<List<ReviewOutDTO>> getAllReviews(
            @RequestParam(name = "minReadingDays", required = false) Integer readingDays,
            @RequestParam(name = "minRate", required = false) Float rate,
            @RequestParam(name = "containSpoilers", required = false) Boolean containSpoilers) {
        List<ReviewOutDTO> reviews = reviewService.getAllReviews(readingDays, rate, containSpoilers);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<ReviewOutDTO> getReviewById(@PathVariable Long reviewId)
            throws ReviewNotFoundException {
        ReviewOutDTO review = reviewService.getReviewById(reviewId);
        return new ResponseEntity<>(review, HttpStatus.OK);
    }

    @GetMapping("/books/{bookId}/reviews")
    public ResponseEntity<List<ReviewOutDTO>> getReviewsByBook(@PathVariable Long bookId)
            throws BookNotFoundException {
        List<ReviewOutDTO> reviews = reviewService.getReviewsByBook(bookId);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @GetMapping("/users/{userId}/reviews")
    public ResponseEntity<List<ReviewOutDTO>> getReviewsByUser(
            @PathVariable Long userId,
            @RequestParam(name = "minRate", required = false) Float rate,
            @RequestParam(name = "containSpoilers", required = false) Boolean containSpoilers)
            throws UserNotFoundException {
        List<ReviewOutDTO> reviews = reviewService.getReviewsByUser(userId, rate, containSpoilers);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @PostMapping("/books/{bookId}/reviews")
    public ResponseEntity<ReviewOutDTO> addReview(
            @PathVariable Long bookId,
            @Valid @RequestBody ReviewInDTO reviewInDTO) throws UserNotFoundException, BookNotFoundException {
        ReviewOutDTO newReview = reviewService.addReview(bookId, reviewInDTO);
        return new ResponseEntity<>(newReview, HttpStatus.CREATED);
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<Void> deleteReview(@PathVariable Long reviewId) throws ReviewNotFoundException {
        reviewService.deleteReview(reviewId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<ReviewOutDTO> updateReview(
            @PathVariable Long reviewId, @Valid @RequestBody ReviewInDTO reviewInDTO)
            throws ReviewNotFoundException, UserNotFoundException {
        ReviewOutDTO updatedReview = reviewService.updateReview(reviewId, reviewInDTO);
        return new ResponseEntity<>(updatedReview, HttpStatus.OK);
    }


    @ExceptionHandler(ReviewNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleReviewNotFoundException
            (ReviewNotFoundException reviewNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(reviewNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleUserNotFoundException(UserNotFoundException userNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(userNotFoundException.getMessage());
        return new  ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BookNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleBookNotFoundException(BookNotFoundException bookNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(bookNotFoundException.getMessage());
        return new  ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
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
