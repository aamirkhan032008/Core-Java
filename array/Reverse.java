package com.array;

public class Reverse {
public static void main(String[] args) {
	int[] arr= {10,50,40,30,60,90};
	System.out.println("Array in Reverse order: ");
	for(int i=arr.length-1;i>=0;i--) {
		System.out.print(arr[i]+",");
	}
}
}
