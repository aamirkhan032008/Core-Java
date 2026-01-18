package com.exception;

public class Numbetrformate {
@SuppressWarnings("unused")
public static void main(String[] args) {
	try {
		int n=Integer.parseInt("ab12");
	}
	catch(NumberFormatException e) {
		System.out.println("String is not a number");
	}
}
}
