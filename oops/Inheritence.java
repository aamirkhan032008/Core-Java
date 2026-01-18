package com.oops;

class Device{
	void devicename() {
		System.out.println("mobile phone");
	}
}
class Computer extends Device{
	void pcname() {
		System.out.println("My computer");
	}
}
interface Game{
	public void ffgame();
}
interface ComputerGame{
	public void Pcgame();
}
class Laptop extends Computer implements Game ,ComputerGame{
	void laptopname() {
		System.out.println("Hp Laptop");
	}
	public void ffgame() {
		System.out.println("Free Fire");
	}
	public void Pcgame() {
		System.out.println("Gta 5 game");
	}
}
public class Inheritence {
public static void main(String[] args) {
	Laptop obj = new Laptop();
	obj.devicename();
	obj.pcname();
	obj.laptopname();
	obj.ffgame();
	obj.Pcgame();
}
}
