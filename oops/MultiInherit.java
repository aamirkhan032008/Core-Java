package com.oops;
class ParentHeater{
	public void heateron() {
		System.out.println("Heater on.....");
	}
}
interface Appliance{
	public void turnon();
}
interface Ac{
	public void turnof();
}
class Heater extends ParentHeater implements Appliance,Ac{
	public void turnon() {
		System.out.println("Appliance On...");
	}
	public void turnof() {
		System.out.println("AC of");
	}
}

public class MultiInherit  {
public static void main(String[] args) {
	Heater hr= new Heater();
	hr.turnof();
	hr.turnon();
	hr.heateron();
}
}
