package com.second.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalException 
{
	@ExceptionHandler
  public ResponseEntity<ApiResponse>handlerresourcenotfoundexception(ResourceNotFoundException ex)
  {
	  String message = ex.getMessage();
	  ApiResponse response = new ApiResponse(ex.getMessage(),
			  false,
			  HttpStatus.NOT_FOUND);
	  
	return new ResponseEntity<ApiResponse>(response,HttpStatus.NOT_FOUND);
	  
  }
}
