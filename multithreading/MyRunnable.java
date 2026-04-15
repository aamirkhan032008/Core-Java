package com.multithreading;

public class MyRunnable implements Runnable {
 public  void run() {
	for(int i=0;i<=5;i++) {
		try {
			Thread.sleep(1000);
		}
		catch (InterruptedException e) {
			System.out.println(e);
		}
		System.out.println("Normal Thread: "+i);
	}
 }
 public static void main(String[] args) {
	 try {
			for(int i=0;i<=5;i++) {
				Thread.sleep(1000);
				System.out.println("Main Thread: "+i);
			}
		}
		catch (InterruptedException e) {
			System.out.println(e);
		}
	MyRunnable obj =new MyRunnable();
	Thread t =new Thread(obj);
	t.start();
}
}
