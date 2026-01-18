package com.array;

public class CopyArray {
public static void main(String[] args) {
	int[] original= {78,60,30,80,71};
	int[] copy=new int[original.length];
	for(int i=0;i<original.length;i++) {
		copy[i]=original[i];
	}
	System.out.println("copied array element: ");
	for(int i=0;i<copy.length;i++) {
		System.out.print(copy[i]+ ",");
	}
}
}
