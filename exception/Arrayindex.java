package com.exception;

public class Arrayindex {
public static void main(String[] args) {
	int[] arr= {1,2,3};
	try {
    	System.out.println(arr[5]);
		return;
	}
	catch(ArrayIndexOutOfBoundsException e) {
		//e.printStackTrace();
		//System.out.println(e.toString());
		System.out.println(e.getMessage());
		System.out.println("the index is wrong");
	}
}
}
