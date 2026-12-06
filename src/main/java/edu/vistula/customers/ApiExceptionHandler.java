package edu.vistula.customers;
import java.util.TreeMap;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
@RestControllerAdvice
public class ApiExceptionHandler {
    @ExceptionHandler(CustomerNotFound.class) ProblemDetail notFound(CustomerNotFound error) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND,error.getMessage());
    }
    @ExceptionHandler(MethodArgumentNotValidException.class) ProblemDetail validation(MethodArgumentNotValidException error) {
        var detail=ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"Please correct the customer fields.");
        var errors=new TreeMap<String,String>();
        error.getBindingResult().getFieldErrors().forEach(e->errors.put(e.getField(),e.getDefaultMessage()));
        detail.setProperty("errors",errors); return detail;
    }
    @ExceptionHandler(HttpMessageNotReadableException.class) ProblemDetail invalidJson() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"Send a JSON object with firstName, lastName and a valid email.");
    }
    @ExceptionHandler(MethodArgumentTypeMismatchException.class) ProblemDetail invalidId() {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST,"Customer ID must be an integer.");
    }
}
