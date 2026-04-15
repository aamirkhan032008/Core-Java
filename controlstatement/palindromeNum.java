package com.controlstatement;

public class palindromeNum {
	public static void main(String[] args) {
	int num=12321;
	int orginal=num;
	int rev=0;
	while(num>0) {
		int digit=num%10;
		rev=rev*10+digit;
		num/=10;
	}
	if(rev==orginal) {
		System.out.println(rev+" is palindrome");
	}
	else {
		System.out.println(rev+" is not palondrome");
	}
	}
}
