package com.oops;

public class ParamiterConstructor {
/*int a;
public  ParamiterConstructor(int s) {
	a=s;
}
public static void main(String[] args) {
	ParamiterConstructor ask =new ParamiterConstructor(19);
	System.out.println(ask.a);
}
}*/
	int leapyear;
	String yearname;
	public ParamiterConstructor(int year ,String name) {
		leapyear=year;
		yearname=name;
	}
	public static void main(String[] args) {
ParamiterConstructor ask=new ParamiterConstructor(2020,"covid");
System.out.println(ask.leapyear+" "+ask.yearname);
	}
	}
	
