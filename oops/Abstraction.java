package com.oops;
abstract class Vehicle{
	abstract void start();
}
class Car extends Vehicle{
	void start() {
		System.out.println("Car start with key");
	}
}
class Bike extends Vehicle{
	void start() {
		System.out.println("bike start with kick");
	}
}
public class Abstraction {
public static void main(String[] args) {
	Vehicle obj = new Car();
	obj.start();
	Vehicle obj1=new Bike();
	obj1.start();
}
}
