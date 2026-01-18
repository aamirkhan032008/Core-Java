package com.controlstatement;

public class StaticExample {
static int count=0;
static void showcount() {
	System.out.println("" +count );
}
public static void main(String[] args) {
	count= 5;
	showcount();
}
}
