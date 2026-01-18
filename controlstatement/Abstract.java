package com.controlstatement;
abstract class Animals{
	abstract void sound();
}
class Dog extends Animals{
	void sound() {
	System.out.println("Dog barks");
}
}
public class Abstract {
public static void main(String[] args) {
	Dog obj=new Dog();
	obj.sound();
}
}
