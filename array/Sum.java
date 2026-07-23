package com.array;

public class Sum {
	public static void main(String[] args) {
		int[] a= {10,30,50,10};
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		System.out.println(sum);
//		int[] a = {10,20,30};
//
//		int[] b = a;
//
//		b[0] = 100;
//
//		System.out.println(a[0]);
//		System.out.println(b[0]);
	}
}
