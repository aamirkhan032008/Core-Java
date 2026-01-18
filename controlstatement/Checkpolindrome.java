package com.controlstatement;

public class Checkpolindrome {
public static void main(String[] args) {
	int a=111;
	int temp=a;
	int rev=0;
	while(a>0) {
		int digit=a%10;
		rev=rev*10+digit;
		a/=10;
	}
	if(rev==temp) {
		System.out.println("polindrome");
	}
	else {
		System.out.println("not polindrome");
		}
}
}
