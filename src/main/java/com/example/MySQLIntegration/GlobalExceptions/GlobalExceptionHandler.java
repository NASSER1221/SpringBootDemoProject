package com.example.MySQLIntegration.GlobalExceptions;

import com.example.MySQLIntegration.Exceptions.EntityIdMismatchException;
import org.hibernate.TypeMismatchException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.HashMap;
import java.util.stream.Collectors;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> validationArgumentException(MethodArgumentNotValidException exception) {

        String errorMessage = exception.getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).
                collect(Collectors.joining(", "));

        return new ResponseEntity<>(errorMessage, HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(EntityIdMismatchException.class)
    public ResponseEntity<HashMap<String,String>> entityExceptionHandler(EntityIdMismatchException exception){

        String errorMessage=exception.getMessage();
        HashMap<String,String> error=new HashMap<>();
        error.put("ErrorType","ID mismatch");
        error.put("message",errorMessage);
        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(TypeMismatchException.class)
    public ResponseEntity<HashMap<String,String>>typeMisMatchError(TypeMismatchException mismatchException){

        HashMap<String,String> error=new HashMap<>();

        error.put("Error","Type Mismatch");
        error.put("Message",mismatchException.getMessage());

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<HashMap<String,String>> missingParameterException(MissingServletRequestParameterException exception){

        HashMap<String,String> error=new HashMap<>();

        error.put("Error","Missing parameter");
        error.put("Message",String.format("The parameter '%s' is missing '%s' ",exception.getParameterName(),
                exception.getParameterType()));

        return new ResponseEntity<>(error,HttpStatus.BAD_REQUEST);

    }

}
