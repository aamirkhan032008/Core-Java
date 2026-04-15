package com.controlstatement;

public class SumOfDigits {
	public static void main(String[] args) {
       int num=123284;
     int sum=0;
     while(num>0) {
	int digit =num%10;
	sum=sum+digit;
	num=num/10;
 }
     System.out.println("Sum of largest: "+ sum);
  }
 }