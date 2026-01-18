package com.String;

public class PalindromeString {
public static void main(String[] args) {
	String as="madam";
	String rev="";
	for(int i=as.length()-1;i>=0;i--) {
		rev=rev+as.charAt(i);
	}
	if(as.equals(rev)) {
		System.out.println(rev+" is a Palindrome");
	}
	else {
		System.out.println(rev+" is not a Palindrome");
	}
}
}
