package com.example.springSecurityPrc.controllers;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springSecurityPrc.ResourceNotFoundException;

@RestController
//@ControllerAdvice
public class HelloController {
	@GetMapping("/hello")
	public String hello() throws ResourceNotFoundException {
		System.out.println("Executed");
		throw new ResourceNotFoundException("user not found");
//		return "hello";
	}
	
	
	

	    @ExceptionHandler(value = ResourceNotFoundException.class)
	    @ResponseStatus(HttpStatus.NOT_FOUND)
	    public ErrorResponse handleResourceNotFound(ResourceNotFoundException ex){
	        return new ErrorResponse(ex.getMessage(), HttpStatus.NOT_FOUND.value());
	    }
	

}
