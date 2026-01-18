package com.array;

import java.util.Arrays;

public class Hetrogenious {
public static void main(String[] args) {
	Object[] arr=new Object[5];
	arr[0]=10;
	arr[1]="Aamir";
	arr[2]=10.5;
	arr[3]='a';
	arr[4]=true;
	System.out.println(Arrays.toString(arr));
	
	System.out.println("using for each loop....");
	for(Object obj:arr) {
		System.out.println(obj);
	}
	System.out.println("using for loop....");
	for(int i=0;i<arr.length;i++) {
		System.out.println(i);
	}
}
}
