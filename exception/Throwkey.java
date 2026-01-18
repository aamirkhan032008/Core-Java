package com.exception;
public class Throwkey {
public static void checkAge(int age) {
	if(age<18) {
		throw new ArithmeticException("Not allowed");
	}
	System.out.println("Allowed");
}
public static void main(String[] args) {
	try {
		checkAge(16);
	}
	catch(Exception e) {
		System.out.println(e.getMessage());
	}
	System.out.println("hi...");
}	
}