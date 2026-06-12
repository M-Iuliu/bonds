package com.emanuel.investing.bonds_assistant.exceptions;

import com.emanuel.investing.bonds_assistant.dtos.ErrorResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;

@ControllerAdvice
public class GlobalExceptions {

    @ExceptionHandler(BondsException.class)
    public ResponseEntity<ErrorResponseDTO> handleBondsException(BondsException ex, HttpServletRequest request) {
        BondsError error = ex.getError();

        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
        errorResponseDTO.setApiPath(request.getRequestURI());
        errorResponseDTO.setErrorCode(error.getStatus());
        errorResponseDTO.setErrorMessage(error.getMessage());
        errorResponseDTO.setErrorTime(LocalDateTime.now());

        return ResponseEntity.status(error.getStatus()).body(errorResponseDTO);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleValidationException(IllegalArgumentException ex, HttpServletRequest request) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
        errorResponseDTO.setApiPath(request.getRequestURI());
        errorResponseDTO.setErrorCode(HttpStatus.BAD_REQUEST);
        errorResponseDTO.setErrorMessage("Validation Error: " + ex.getMessage());
        errorResponseDTO.setErrorTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseDTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDTO> handleException(Exception ex, HttpServletRequest request) {
        ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO();
        errorResponseDTO.setApiPath(request.getRequestURI());
        errorResponseDTO.setErrorCode(HttpStatus.INTERNAL_SERVER_ERROR);
        errorResponseDTO.setErrorMessage(ex.getMessage());
        errorResponseDTO.setErrorTime(LocalDateTime.now());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponseDTO);
    }
}
