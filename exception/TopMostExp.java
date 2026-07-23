package com.exception;

public class TopMostExp {
public static void main(String[] args) {
/*  1. NullPointerException
	String str=null;
	System.out.println(str.length()); */
	
/*	2. ClassCastException 
	Object obj = new Object();
	String s=(String)obj;
	System.out.println(s);   */
	
/* 3. IllegalArgumentException
	Thread th=new Thread();
	th.setPriority(10);
	th.setPriority(100);  */

/* 4. NumberFormatException
	int i=Integer.parseInt("100");
	int j=Integer.parseInt("ten");   */

   //IllegalThreadStateException
	Thread th=new Thread();
	th.start();
	th.start();   
	
	
}
}
