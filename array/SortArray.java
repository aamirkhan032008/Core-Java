package com.array;

public class SortArray {
public static void main(String[] args) {
	int[] arr= {1,2,3,4,5,6};
	for(int i=0;i<arr.length-1;i++) {
		for(int j=0;j<arr.length-1-1;j++) {
			if(arr[j]>arr[j+1]) {
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}
		}
	}
	System.out.println("Array sorted inascending order: ");
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+",");
	}
}
}
