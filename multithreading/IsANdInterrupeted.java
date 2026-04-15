package com.multithreading;

public class IsANdInterrupeted extends Thread{
public void run() {
	System.out.println(Thread.interrupted());
//	System.out.println(Thread.currentThread().isInterrupted());
	try {
		for(int i=1;i<=5;i++) {
			System.out.println("Normal Thread - "+i);
			Thread.sleep(1000);
			System.out.println(Thread.interrupted());
		}
	}
	catch (Exception e) {
		System.out.println("Thread Interruped - "+ e);
	}
}
public static void main(String[] args) {
	IsANdInterrupeted th=new IsANdInterrupeted();
	th.start();
	th.interrupt();
}
}
