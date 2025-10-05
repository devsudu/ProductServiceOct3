package dev.sudu.productserviceoct3.advices;

import dev.sudu.productserviceoct3.dtos.ApiResponse;
import dev.sudu.productserviceoct3.models.ResponseStatus;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionAdvice {
    @ExceptionHandler(Exception.class)
    public ApiResponse<Object> exceptionHandler(Exception e) {
        return new ApiResponse<>(ResponseStatus.ERROR.toString(), HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }
}
