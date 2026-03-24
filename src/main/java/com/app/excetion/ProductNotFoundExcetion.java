package com.app.excetion;

public class ProductNotFoundExcetion extends RuntimeException{
	public ProductNotFoundExcetion() {;}
	public ProductNotFoundExcetion(String message) {
		super(message);
		
	}

}
