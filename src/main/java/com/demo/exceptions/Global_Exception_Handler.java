package com.demo.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice // it will handle all controllers exceptions 

public class Global_Exception_Handler {
	
	//handle specific  exception 
	@ExceptionHandler(Resource_Not_Found_Exception.class)
	public ResponseEntity<String> handleNotFound(Resource_Not_Found_Exception exp){
		return new ResponseEntity<String>(exp.getMessage(), HttpStatus.NOT_FOUND);
	}
	  
	// handle validation
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String,String>> handleValidation(
			MethodArgumentNotValidException ex)
	{
		Map<String, String> errors=new HashMap<>();
		ex.getBindingResult().getFieldErrors().forEach(
				e->errors.put(e.getField(),e.getDefaultMessage())
				);
		return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	
	}
	
	

}
