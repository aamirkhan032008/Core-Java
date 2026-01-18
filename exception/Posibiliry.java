package com.exception;

public class Posibiliry {
public static void main(String[] args) {
	try {
		int num=90/0;
		System.out.println(num);
	}
	finally {
		System.out.println("Finally executed");
		try {
			int num=90/0;
			System.out.println(num);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		finally {
			System.out.println("EXCEPTION HANDLED");
		}
	}
}
}
