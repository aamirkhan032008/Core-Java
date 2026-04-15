package com.String;

public class NonModify {
public static void main(String[] args) {
	String name="Java programming language";
	String[] parts=name.trim().split(" ",3);
	for(String part:parts) {
		System.out.println(part);
	}
}
}
