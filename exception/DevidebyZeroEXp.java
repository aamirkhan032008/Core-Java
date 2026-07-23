package com.exception;

public class DevidebyZeroEXp {
@SuppressWarnings("unused")
public static void main(String[] args) {
	System.out.println("1");
	try {
		System.out.println("2");
		System.out.println("3");
		System.out.println("4");
		//System.exit(0);
		int num=10/0;
		System.out.println("5");
		System.out.println("6");
		System.out.println("7");
		
	}
	catch(ArithmeticException e) {
		System.out.println("8");
		System.out.println("9");
		System.out.println("Zero is undevisual");
	}
	finally {   // clean up code
		System.out.println("its always run");
	}
}
}
