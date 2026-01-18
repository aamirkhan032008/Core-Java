package com.String;

public class ReplaceString {
   public static void main(String[] args) {
	String s="this is book";
	System.out.println(s.replace("is", "was"));
	System.out.println(s.replaceFirst("is", "was"));
	System.out.println(s.replaceAll("is", "was"));
	System.out.println(s.replaceAll("is(.)", "was"));
	System.out.println(s.replaceAll("is(.*)", "was"));
	
}    
}
