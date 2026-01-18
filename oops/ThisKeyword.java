package com.oops;

public class ThisKeyword {
/*int a;
public ThisKeyword(int a) {
	this.a=a;	
}
public static void main(String[] args) {
	ThisKeyword obj=new ThisKeyword(10);
	System.out.println(obj.a);
}
}*/
	int year;
 String  yearname;
public ThisKeyword(String yearname) {
	this(2019,yearname);
}
public ThisKeyword(int year ,String yearname) {
	this.year=year;
	this.yearname=yearname;	
}
public void print () {
	System.out.println(year + " " + yearname);
}
public static void main(String[] args) {
	ThisKeyword	obj1=new ThisKeyword("covid19");
	ThisKeyword	obj2=new ThisKeyword(2020,"is leap year");
	obj1.print();
	obj2.print();
}
}

