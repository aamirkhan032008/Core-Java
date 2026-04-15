package com.controlstatement;

public class LargestDigit {
public static void main(String[] args) {
	int num =12349;
	int largest=0;
	while (num !=0) {
		int temp=num%10;
		if(largest < temp) {
			largest=temp;
		}
		num/=10;
	}
	System.out.println("Largest digit is: " +largest);
}
}
