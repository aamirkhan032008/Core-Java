package com.String;

public class StringBufferMethods {
public static void main(String[] args) {
	//StringBuffer sb=new StringBuffer("Aamir");
	StringBuilder sb=new StringBuilder("Aamir");
	System.out.println(sb.capacity());
	System.out.println(sb.length());
	System.out.println(sb.append("khan"));
	System.out.println(sb.insert(1, "A"));
	System.out.println(sb.replace(0, 3, "Aa"));
	sb.ensureCapacity(100);
	System.out.println(sb.capacity());
	System.out.println(sb.charAt(6));
	System.out.println(sb.indexOf("k"));
	System.out.println(sb.lastIndexOf("a"));
	System.out.println(sb.substring(5));
	System.out.println(sb.subSequence(1, 8));
	System.out.println(sb.toString());
	System.out.println(sb.delete(1, 4));
	System.out.println(sb.reverse());
	System.out.println(sb.deleteCharAt(5));
}
}
