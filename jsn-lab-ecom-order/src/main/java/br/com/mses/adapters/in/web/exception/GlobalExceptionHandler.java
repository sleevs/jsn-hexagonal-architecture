package br.com.mses.adapters.in.web.exception;

import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import br.com.mses.adapters.in.web.dto.ErrorResponseDto;
import br.com.mses.domain.exception.OrderNotFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {
    
    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> habdleOrderNotFound(OrderNotFoundException ex){
        
       
        ErrorResponseDto error = new ErrorResponseDto(ex.getMessage(), String.valueOf(HttpStatus.NOT_FOUND.value()),Instant.now().toEpochMilli() );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
