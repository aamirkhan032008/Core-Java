package com.oops;
class Order{
	void showorderdetails() {
		System.out.println("This is a general order ...");
	}
}
class OnlineOrder extends Order{
	void showonlineorder() {
		System.out.println("This is a online order ...");
	}
}
interface Offlineorder{
	void showofflineorder();
}
class Trackable extends OnlineOrder implements Offlineorder{
	public void showofflineorder() {
		System.out.println("This order is offline ...");
	}
}
public class HybridEx {
	public static void main(String[] args) {
		Trackable tk = new Trackable();
		tk.showorderdetails();
		tk.showonlineorder();
		tk.showofflineorder();
	}
}
