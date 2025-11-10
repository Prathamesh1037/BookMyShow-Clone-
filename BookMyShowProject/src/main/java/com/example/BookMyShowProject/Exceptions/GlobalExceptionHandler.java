package com.example.BookMyShowProject.Exceptions;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalExceptionHandler {
       
	   public ResponseEntity<?> resourceNotFoundException(ResourceNotFoundException ex, WebRequest request)
	   {
		   ErrorResponse errorDetails = new ErrorResponse(new Date(),HttpStatus.NOT_FOUND.value(),"Not Found",ex.getMessage(),request.getDescription(false));
		   
		   return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
	   }
	   
	   @ExceptionHandler (SeatUnavailableException.class)
	   public ResponseEntity<?> seatUnavailableException(SeatUnavailableException ex, WebRequest request)
	   {
		   ErrorResponse errorDetails = new ErrorResponse(new Date(),HttpStatus.NOT_FOUND.value(),"Not Found",ex.getMessage(),request.getDescription(false));
		   
		   return new ResponseEntity<>(errorDetails,HttpStatus.NOT_FOUND);
	   }
	   
	   @ExceptionHandler (Exception.class)
	   public ResponseEntity<?> globalException(Exception ex, WebRequest request)
	   {
		   ErrorResponse errorDetails = new ErrorResponse(new Date(),HttpStatus.INTERNAL_SERVER_ERROR.value(),"Server Error",ex.getMessage(),request.getDescription(false));
		   
		   return new ResponseEntity<>(errorDetails,HttpStatus.INTERNAL_SERVER_ERROR);
	   }
}
