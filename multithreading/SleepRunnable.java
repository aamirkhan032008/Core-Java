package com.multithreading;

public class SleepRunnable implements Runnable {
public void  run() {
 
	 try {
		 for(int i=0;i<=5;i++) {
		 Thread.sleep(1000);
		 System.out.println(Thread.currentThread().getName()+" : "+ i);
	 }
	 }
	 catch (Exception e) {
		 System.out.println(e);
	} 
 }
public static void main(String[] args) throws InterruptedException {
	SleepRunnable sp =new SleepRunnable();
	Thread thread =new Thread(sp);
	thread.start();
	thread.join();
	try {
		 for(int i=0;i<=5;i++) {
			 Thread.sleep(1000);
			 System.out.println(Thread.currentThread().getName()+" : "+ i);
		 }
		 } 
	 catch (Exception e) {
		 System.out.println(e);
	}
	}
}

