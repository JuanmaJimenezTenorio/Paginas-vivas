package com.juanmajt.paginas_vivas.controller;

import com.juanmajt.paginas_vivas.dto.PublisherInDTO;
import com.juanmajt.paginas_vivas.dto.PublisherOutDTO;
import com.juanmajt.paginas_vivas.exception.ErrorDTO;
import com.juanmajt.paginas_vivas.exception.PublisherExistsAlreadyException;
import com.juanmajt.paginas_vivas.exception.PublisherHasBookException;
import com.juanmajt.paginas_vivas.exception.PublisherNotFoundException;
import com.juanmajt.paginas_vivas.service.PublisherService;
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
public class PublisherController {

    @Autowired
    private PublisherService publisherService;

    @GetMapping("/publishers")
    public ResponseEntity<List<PublisherOutDTO>> getAllPublishers
            (@RequestParam(name = "minEbookRatio", required = false) Float ebookRatio,
             @RequestParam(name = "active", required = false) Boolean active,
             @RequestParam(name = "postalCode", required = false) Integer postalCode) {
        List<PublisherOutDTO> publishers = publisherService.getAllPublishers(ebookRatio, active, postalCode);
        return new ResponseEntity<>(publishers, HttpStatus.OK);
    }

    @GetMapping("/publishers/{publisherId}")
    public ResponseEntity<PublisherOutDTO> getPublisherById(@PathVariable Long publisherId)
            throws PublisherNotFoundException {
        PublisherOutDTO publisher = publisherService.getPublisherById(publisherId);
        return new ResponseEntity<>(publisher, HttpStatus.OK);
    }

    @PostMapping("/publishers")
    public ResponseEntity<PublisherOutDTO> addPublisher(@Valid @RequestBody PublisherInDTO publisherInDTO)
            throws PublisherExistsAlreadyException {
        PublisherOutDTO newPublisher = publisherService.addPublisher(publisherInDTO);
        return new ResponseEntity<>(newPublisher, HttpStatus.CREATED);
    }

    @DeleteMapping("/publishers/{publisherId}")
    public ResponseEntity<Void> deletePublisher(@PathVariable Long publisherId)
            throws PublisherNotFoundException, PublisherHasBookException {
        publisherService.deletePublisher(publisherId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/publishers/{publisherId}")
    public ResponseEntity<PublisherOutDTO> updatePublisher(
            @PathVariable Long publisherId, @Valid @RequestBody PublisherInDTO publisherInDTO)
            throws PublisherNotFoundException, PublisherExistsAlreadyException {
        PublisherOutDTO updatedPublisher = publisherService.updatePublisher(publisherId, publisherInDTO);
        return new ResponseEntity<>(updatedPublisher, HttpStatus.OK);
    }

    @ExceptionHandler(PublisherExistsAlreadyException.class)
    public ResponseEntity<ErrorDTO> handlePublisherExistsAlreadyException
            (PublisherExistsAlreadyException publisherExistsAlreadyException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(409);
        errorDTO.setErrorMessage(publisherExistsAlreadyException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(PublisherNotFoundException.class)
    public ResponseEntity<ErrorDTO> handlePublisherNotFoundException
            (PublisherNotFoundException publisherNotFoundException) {
        ErrorDTO errorDTO = new ErrorDTO();
        errorDTO.setErrorCode(404);
        errorDTO.setErrorMessage(publisherNotFoundException.getMessage());
        return new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PublisherHasBookException.class)
    public ResponseEntity<ErrorDTO> handlePublisherHasBooksException
            (PublisherHasBookException ex) {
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
