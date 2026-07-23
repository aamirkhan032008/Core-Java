package com.exception;

public class DefaultException {
public static void main(String[] args) {
	doStuff();
	System.out.println(10/0);
}

public static void doStuff() {
	domoreStuff();
	System.out.println("Hiii");
	//System.out.println(10/0);
}
public static void domoreStuff() {
	System.out.println("Hello");
}
}
