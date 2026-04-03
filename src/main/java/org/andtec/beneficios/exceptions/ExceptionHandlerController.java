package org.andtec.beneficios.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerController {
@ExceptionHandler(BeneficioNotFoundException.class)
    public ResponseEntity<ErroResponse> handleBeneficioNotFoundException(BeneficioNotFoundException ex) {
    return ResponseEntity.badRequest().body(
            ErroResponse.builder()
                    .message(ex.getMessage())
                    .errorCode(HttpStatus.BAD_REQUEST.value())
                    .timestamp(java.time.LocalDateTime.now())
                    .build()
    );
    }
@ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErroResponse> handleIllegalArgumentException(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(
                ErroResponse.builder()
                        .message(ex.getMessage())
                        .errorCode(HttpStatus.BAD_REQUEST.value())
                        .timestamp(java.time.LocalDateTime.now())
                        .build()
        );
    }
@ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ErroResponse> handleIllegalStateException(IllegalStateException ex) {
        return ResponseEntity.badRequest().body(
                ErroResponse.builder()
                        .message(ex.getMessage())
                        .errorCode(HttpStatus.BAD_REQUEST.value())
                        .timestamp(java.time.LocalDateTime.now())
                        .build()
        );
    }
    @ExceptionHandler(FuncionarioServiceException.class)
    public ResponseEntity<ErroResponse> handleFuncionarioServiceException(FuncionarioServiceException ex) {
        return ResponseEntity.badRequest().body(
                ErroResponse.builder()
                        .message(ex.getMessage())
                        .errorCode(HttpStatus.BAD_REQUEST.value())
                        .timestamp(java.time.LocalDateTime.now())
                        .build()
        );
    }



}
