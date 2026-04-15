package com.multithreading;

public class InterrupMethods extends Thread{
public void run() {
	try {
		for(int i=1;i<=5;i++) {
			System.out.println("Normal Thread - "+i);
			Thread.sleep(1000);
		}
	}
	catch (Exception e) {
		System.out.println("Thread Interrupt - "+ e);
	}
}
public static void main(String[] args) {
	InterrupMethods im=new InterrupMethods();
	im.start();
	im.interrupt();	
}
}
