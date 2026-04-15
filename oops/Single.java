package com.oops;
class Base{
	public void show() {
		System.out.println("Hii");
	}
}
class Dreived extends Base{
	public void display() {
		System.out.println("Byee");
	}
}
public class Single {
public static void main(String[] args) {
	Dreived d  =new Dreived();
	d.display();
	d.show();
}
}