package com.controlstatement;

public class ArmStrongNum {
public static void main(String[] args) {
	int num=153;
	int orginal=num;
	int sum=0;
	while(num>0) {
		int digit=num%10;
		sum=sum+(digit*digit*digit);
		num/=10;
	}
	if(sum==orginal) {
		System.out.println(sum+" is Armstrong number");
	}
	else {
		System.out.println(sum+" is not Armstrong number");
	}
}
}
