package com.multithreading;

public class ThreadPriority extends Thread{
public void run() {
	//for(int i=0;i<=5;i++) {
		System.out.println("child thread");
	//}
		System.out.println("child thread priority: "+Thread.currentThread().getPriority());
}
public static void main(String[] args) {
	System.out.println("Main Thread");
	System.out.println("Main thread old priority: "+Thread.currentThread().getPriority());
	Thread.currentThread().setPriority(10);
	System.out.println("Main thread new priority: "+Thread.currentThread().getPriority());
	ThreadPriority td =new ThreadPriority();
	td.setPriority(4);
	td.start();
	//for(int i=0;i<=5;i++) {
		//System.out.println("Main Thread: ");
	//}
}
}
