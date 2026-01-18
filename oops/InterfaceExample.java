package com.oops;
interface Showroom{
	public void show();	
}
interface CarShowroom{
	public void carshow();
}
class Buyer implements Showroom ,CarShowroom{
	public void show() {
		System.out.println("show me your bike");
	}
	public void carshow() {
		System.out.println("Show me Car");
	}
}
public class InterfaceExample {
public static void main(String[] args) {
	Buyer buy=new Buyer();
	buy.show();	
	buy.carshow();
	//CarShowroom buy1=new Buyer();
}
}
