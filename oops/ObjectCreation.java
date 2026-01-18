package com.oops;

public class ObjectCreation{
	   void objectCreation() {
		System.out.println("i create 5 objects");		
	}
public static void main(String[] args) throws Exception{
	ObjectCreation obj1 = new ObjectCreation();
	obj1.objectCreation();	
	//Class<?> c=Class.forName("com.oops.ObjectCreation");
	//ObjectCreation obj=(ObjectCreation)c.newInstance();
	//obj.ObjectCreation();
}
}
