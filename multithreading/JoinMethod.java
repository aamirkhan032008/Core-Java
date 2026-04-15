package com.multithreading;

public class JoinMethod extends Thread {
	static Thread mainthread;
public void run() {
	try {
		mainthread.join();
		for(int i=1;i<=5;i++) {
			System.out.println("child Thread: "+ i);
			Thread.sleep(1000);
		}
	}
	catch(Exception e) {
		System.out.println(e);
	}
}
public static void main(String[] args) {
	 mainthread=Thread.currentThread();
	JoinMethod th=new JoinMethod();
	th.start();
	try {
		for(int i=1;i<=5;i++) {
			System.out.println("main Thread: "+ i);
			Thread.sleep(1000);
		}
	}
	catch(Exception e) {
		System.out.println(e);
	}
}
}
