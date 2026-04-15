package com.controlstatement;

public class SmallGreater {
public static void main(String[] args) {
	int num=805311;
	int max=0;
	int min=9;
	while(num!=0) {
		int temp=num%10;
		if(temp>max) {
			max=temp;
		}
		if(temp<min) {
			min=temp;
		}
		num/=10;
	}
	System.out.println("max digit is: "+max);
	System.out.println("Min digit is: "+min  );
}
}
