package com.exception;

public class MultiCach {
@SuppressWarnings("unused")
public static void main(String[] args) {
	try {
		int n=10/0;
		int[] arr=new int[3];
		System.out.println(arr[4]);
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("");
	}
	catch(ArithmeticException e) {
		System.out.println("Arithmetic issu");
	}	
}
}
