package com.oops;
class Google{
	public void pay() {
		System.out.println("Payment Success throw Google...");
	}
}
class PayTm extends Google{
	public void pay() {
		System.out.println("Payment Success throw PayTm...");
	}
}
public class Runtime {
public static void main(String[] args) {
	Google gl=new Google();
	gl.pay();
	
	Google pt=new PayTm();
	pt.pay();
}
}
