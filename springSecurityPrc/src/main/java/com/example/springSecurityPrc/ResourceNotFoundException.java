package com.example.springSecurityPrc;

public class ResourceNotFoundException extends Exception{
	private String str;
	public ResourceNotFoundException(String str) {
		// TODO Auto-generated constructor stub
		this.str = str;
	}
	
	public String toString() {
		return str;
	}
}
