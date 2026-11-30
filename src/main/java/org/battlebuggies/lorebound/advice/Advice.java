package org.battlebuggies.lorebound.advice;

import org.battlebuggies.lorebound.exceptions.CampaignNotFound;
import org.battlebuggies.lorebound.exceptions.ErrorMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDate;

@ControllerAdvice
public class Advice {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorMessage> globalExceptionHandler (Exception ex, WebRequest request){
        ErrorMessage message = new ErrorMessage(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                LocalDate.now(),
                ex.getMessage() + " name: " + ex.getClass().getName(),
                request.getDescription(false));
        return new ResponseEntity<>(message, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(CampaignNotFound.class)
    public ResponseEntity<ErrorMessage> handleCampaignNotFound(CampaignNotFound e, WebRequest request) {
        LocalDate now = LocalDate.now();
        ErrorMessage message = new ErrorMessage(
                HttpStatus.NOT_FOUND.value(),
                now,
                e.getMessage() + e.getClass().getName(),
                request.getDescription(false)

        );
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }
}
