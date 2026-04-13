package ru.netology.authorizationservice.advice;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ru.netology.authorizationservice.Exception.InvalidCredentials;
import ru.netology.authorizationservice.Exception.UnauthorizedUser;

@RestControllerAdvice
public class ExceptionHandlerAdvice {
@ExceptionHandler(InvalidCredentials.class)
@ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handlerIc(InvalidCredentials e){
      return  e.getMessage();
    }
    @ExceptionHandler(UnauthorizedUser.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public String handlerUu(UnauthorizedUser e){
    return  e.getMessage();
    }
}
