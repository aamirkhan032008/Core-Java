package com.exception;

public class MultipleException {
public static void main(String[] args) {
	try {
		@SuppressWarnings("unused")
		int a=10/0;
		Integer.parseInt("abc");
	}
	catch(ArithmeticException | NumberFormatException e) {
		System.out.println("Erroe: "+e);
	}
	System.out.println("Successfully run....");
}
}
