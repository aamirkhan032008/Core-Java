package com.String;

public class SearchingMethods {
public static void main(String[] args) {
	String as="aamir khan";
	System.out.println(as.indexOf('a'));
	System.out.println(as.lastIndexOf('a'));
	System.out.println(as.charAt(6));
	System.out.println(as.contains("aamir"));
	System.out.println(as.contentEquals(as));
	System.out.println(as.contentEquals("aamir"));
	System.out.println(as.startsWith("aamir"));
	System.out.println(as.startsWith("aa",0 ));
	System.out.println(as.endsWith("aa"));
}
}
