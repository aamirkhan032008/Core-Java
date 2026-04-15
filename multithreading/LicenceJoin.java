package com.multithreading;

class Medical extends Thread{
	public void run() {
		try {
			
			System.out.println("Medical Start");
			Thread.sleep(3000);
			System.out.println("Medal completed");
		}
		catch (Exception e) {
			System.out.println(e);
		}
	}
}
class TestDrive extends Thread{
	public void run() {
		try {
			Thread.sleep(1000);
			System.out.println("Test Drive Start");
			Thread.sleep(5000);
			System.out.println("Test Drive completed");
		}
		catch (Exception e) {
			System.out.println(e);
		}
	}
}
class OfficerSign extends Thread{
	public void run() {
		try {
			Thread.sleep(1000);
			System.out.println("Officer takes file");
			Thread.sleep(3000);
			System.out.println("officer works completed");
		}
		catch (Exception e) {
			System.out.println(e);
		}
	}
}
public class LicenceJoin {
public static void main(String[] args) throws InterruptedException {
	
	Medical md=new Medical();
	md.start();
	md.join();
	
	TestDrive td= new TestDrive();
	td.start();
	td.join();
	
	OfficerSign os=new OfficerSign();
	os.start();	
}
}
