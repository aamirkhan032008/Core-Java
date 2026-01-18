package com.controlstatement;

public class NestedIf {
public static void main(String[] args) {
	int num=90;
	//int num=-90;
	//int num=0;
	if(num>0) {
		if(num%2==0) {
			System.out.println("the number is positive and even:"+ num);
		}
		else {
			System.out.println("the number is negative and odd:"+ num);
		}
	}
		else {
			System.out.println("The number is invalid:" + num);
		}
	}
}

