package com.array;

public class SecondLarg {
public static void main(String[] args) {
	int[] arr= {10,45,32,67,21};
	int largest=arr[0];
	int secondlargest=arr[0];
	for(int i=1;i<arr.length;i++) {
		if(arr[i]>largest) {
			secondlargest=largest;
			largest=arr[i];
		}
		else if (arr[i]>secondlargest && arr[i] !=largest) {
			secondlargest=arr[i];
		}	
	}
	System.out.println(largest +" is Largest Number");
	System.out.println(secondlargest+" is SecondLargest NUmber");
}
}
