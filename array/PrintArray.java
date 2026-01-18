package com.array;
public class PrintArray {
public static void main(String[] args) {
	int a[]= {10,20,60};
	/*for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+",");
	}*/
	for(int i:a) {
		System.out.print(i+",");
	}
	//System.out.println(a.length);
	
}
}
