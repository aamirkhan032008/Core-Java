package com.exception;

public class Nullpointer {
public static void main(String[] args) {
	Nullpointer nul=new Nullpointer();
	try {
	nul.nulpointer();
	}
	catch(NullPointerException e) {
		System.out.println(e.getMessage());
	}
}
	@SuppressWarnings("null")
	public void nulpointer() {
		String as=null;
		System.out.println(as.charAt(2));
		
	}
	
}
