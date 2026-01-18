package com.oops;
class Engine{
	void start() {
		System.out.println("Engine Started");
	}
}
class Carc{
	private Engine engine;
	Carc(){
		engine =new Engine();
	}
	void drive() {
		engine.start();
		System.out.println("Car is moving");
	}
}
public class CompositionDemo {
public static void main(String[] args) {
	Carc c=new Carc();
	c.drive();
}
}
