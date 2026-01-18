package com.array;

public class Sum {
	public static void main(String[] args) {
		int[] a= {10,30,50,10};
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		System.out.println(sum);
	}
}
