package com.array;

public class CompareArray {
public static void main(String[] args) {
	int[] a1= {99,84,83,57};
	int[] a2= {99,84,83,57};
	boolean isequal =true;
	if(a1.length !=a2.length) {
		isequal =false;
	}
	else {
		for(int i=0;i<=a1.length;i++) {
			if(a1.length!=a2.length) {
				isequal =false;
				break;
			}
		}
	}
	if(isequal) {
		System.out.println("Both are equal");
	}
	else {
		System.out.println("Both are not equal");
	}
}
}
