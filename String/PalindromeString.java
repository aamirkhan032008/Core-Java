package com.String;

public class PalindromeString {
public static void main(String[] args) {
	String as="madam";
	String rev="";
	for(int i=as.length()-1;i>=0;i--) {
		rev+=as.charAt(i);
	}
	if(as.equals(rev)) {
		System.out.println(as+" is Palindrome");
	}
	else {
		System.out.println(as+" is not palindrome");
	}
}
}
