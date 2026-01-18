package com.array;

public class EvenOddCount {
public static void main(String[] args) {
	int[] a= {19,30,53,54,76,89};
	int evencount=0,oddcount=0;
	for(int i=0;i<a.length;i++) {
		if(a[i]%2==0)
			evencount++;
		else
			oddcount++;
	}
	System.out.println("Total Even number is: "+evencount);
	System.out.println("Total Odd number is: "+oddcount);
}
}
