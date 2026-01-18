								package com.String;

public class PlusOperator {
public static void main(String[] args) {
	String a="Aamir";
	String b="Khan";
	System.out.println(a.concat(b));
	System.out.println(a+" "+b);
	/*System.out.println(a+28+2);
	System.out.println(28+2+a);
	System.out.println(28+a+2);
	System.out.println(a+20/10);*/
	System.out.println(String.join(",", a,b));
	String ab=" my self aamir khan";	
	System.out.println(ab.substring(3, 19));
	System.out.println(ab.substring(4));
	System.out.println(ab.subSequence(3, 19));
	
}
}
