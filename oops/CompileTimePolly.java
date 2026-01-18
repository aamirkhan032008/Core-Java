package com.oops;

public class CompileTimePolly{ //dynamic method dispatch,method overloading.   
public int addition(int a,int b) {
	return a+b;
}
public int addition (int a,int b, int c) {
	return a+b+c;
}
public double addition(double x,double y) {
	return x+y;
}
public static void main(String[] args) {
	CompileTimePolly obj = new CompileTimePolly();
	int result=obj.addition(99, 101);
	 System.out.println("Addition of two integers: " + result);
	int res1=obj.addition(80, 52, 68);
	System.out.println("Addition of three integers: " + res1);
	double res2=obj.addition(99.5, 100.5);
	System.out.println("Addition of two doubles: " + res2);
}
}
