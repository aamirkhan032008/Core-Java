package com.exception;

public class NestedTry {
public static void main(String[] args) {
	try {
		@SuppressWarnings("unused")
		int a=10/0;
		try {
			int[] arr=new int[3];
			arr[5]=20;
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("inner catch: Array indec is wrong!");
		}
	}
		catch(ArithmeticException e) {
			System.err.println("Outer catch: cannot divide by zero!");
		}
		finally {
			System.out.println("successful run");
		}
}
}
