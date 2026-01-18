package com.controlstatement;

public class CheckNumberPositive {
public static void main(String[] args) {
	int num=90;
	if(num>0) {
		System.out.println(num+" is positive");
	}
	else if(num<0) {
		System.out.println(num+" is negative");
	}
	else {
		System.out.println(num+" is zero");
	}
}
}
