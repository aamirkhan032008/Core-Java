package com.oops;

/*abstract class Shape{
	abstract void watchshape();
}
class Size extends Shape{
	public void watchshape() {
		 System.out.println("Watch shape is circle");
	 }
	void watchsize() {
		System.out.println("the size is 15cm");
	}
}*/
interface Watch{
	public void watchname();
}
interface Shape{
	public void watchshape();
}
class Size implements Watch,Shape{
	public void watchname() {
		System.out.println("Watch name is Rado");
	}
	public void watchshape() {
		System.out.println("The shape is circle");
	}
	void watchsize() {
		System.out.println("The size is: 15cm");
	}
}
public class AbstractTest {
public static void main(String[] args) {
	Size sp=new Size();
	sp.watchname();
	sp.watchshape();
	sp.watchsize();
	
}
}
