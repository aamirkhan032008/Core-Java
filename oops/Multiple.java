package com.oops;

interface Flyable{
	public void fly();
}
interface Swimmable{
	public void swim();
}
class Duck implements Flyable,Swimmable{
	public void fly() {
		System.out.println("Duck flies ...");
	}
	public void swim() {
		System.out.println("Duck swims ...");
	}
	
}
public class Multiple {
	public static void main(String[] args) {
		Duck  dk = new Duck();
		dk.fly();
		dk.swim();
	}
 
 }
