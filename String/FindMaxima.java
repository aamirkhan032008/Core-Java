package com.String;

public class FindMaxima {
public static void main(String[] args) {
	String sb="this is a boy";
	sb=sb.replaceAll("\\s", "");
	System.out.println(sb);
	int[] arr=new int[127];
	for(int i=0;i<sb.length();i++) {
		arr[sb.charAt(i)]=arr[sb.charAt(i)]+1;
	}
	int max =-1;
	char c =' ';
	for(int i=0;i<sb.length();i++) {
		if(max<arr[sb.charAt(i)]) {
			max=arr[sb.charAt(i)];
			c=sb.charAt(i);
		}
	}
	System.out.println("maximum repeated character is "+c);
}
}
