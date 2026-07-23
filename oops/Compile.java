package com.oops;
class Display{
	public int show(int a,int b ) {
		return a+b;
	}
	public int show(int a,int b,int c) {
		return a+b-c;
	}
}
public class Compile {
public static void main(String[] args) {
	Display ds=new Display();
	System.out.println(ds.show(20, 30));
	System.out.println(ds.show(20, 35, 30));
}
}
