package com.String;

public class RevPalindrome {
public static void main(String[] args) {
	String as="maam";
	String sa="";
	for(int i=as.length()-1;i>=0;i--) {
		sa=sa+as.charAt(i);
	}
	System.out.println("reverse: "+sa);
	if(as.equals(sa)) {
		System.out.println(sa+" is a palndrome");
	}
	else {
		System.out.println(sa+" is not a palindrome");
	}
}
}
