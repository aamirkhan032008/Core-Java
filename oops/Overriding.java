package com.oops;

 class Manage{
	void empid() {
		System.out.println("first empid is: 28");
	}
}
class Manager extends Manage{
	@Override
	void empid() {
		System.out.println("second empid is: 101");
	}
}
public class Overriding {
public static void main(String[] args) {
	Manage obj1=new Manage();
	obj1.empid();
	Manage obj2 =new Manager();
     obj2.empid(); 

}
}
