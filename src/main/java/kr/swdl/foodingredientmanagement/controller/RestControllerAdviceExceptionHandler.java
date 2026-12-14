package kr.swdl.foodingredientmanagement.controller;

import kr.swdl.foodingredientmanagement.exception.*;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class RestControllerAdviceExceptionHandler {

    @ExceptionHandler({
            BusinessException.class,
            NoSuchElementException.class,

    })
    public ResponseEntity<?> handleException(RuntimeException e) {
        return ResponseEntity.status(mappingExceptionToHttpStatus(e)).body(e.getClass().toString());
    }


    private HttpStatus mappingExceptionToHttpStatus(RuntimeException e) {
        if (e instanceof NotFoundException
        || e instanceof NoSuchElementException) {
            return HttpStatus.NOT_FOUND;
        }
        if (e instanceof CreateFailedException
        || e instanceof UpdateFailedException) {
            return HttpStatus.CONFLICT;
        }
        if (e instanceof InvalidRefreshTokenException) {
            return HttpStatus.UNAUTHORIZED;
        }
        return HttpStatus.INTERNAL_SERVER_ERROR; // 분리되지 않은 예외
    }
}
