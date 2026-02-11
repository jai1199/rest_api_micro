package com.second.exception;

public class ResourceNotFoundException extends RuntimeException
{
 public ResourceNotFoundException()
 {
	System.out.println("resource not found in server"); 
 }
 public ResourceNotFoundException(String message)
 {
	 super(message);
 }
 
}
