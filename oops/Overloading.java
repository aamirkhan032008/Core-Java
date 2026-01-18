package com.oops;

public class Overloading { 
public int add(int a,int b,int c){
	return a+b+c;
}
public double  add(double a,double b) {
	return a+b;
}
public static void main(String[] args) {
Overloading obj = new Overloading();
int res =obj.add(900, 500, 600);
System.out.println("Sum of Three number is: "+res);
double res1=obj.add(100.00, 50.00);
System.out.println("Sum of Two number is: "+res1);
}
}
