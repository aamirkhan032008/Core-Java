package com.multithreading;

public class DaemonThreds extends Thread{
public void run() {
	if(Thread.currentThread().isDaemon()) {
		System.out.println("Daemon Thread");
	}
	else {
		System.out.println("Child Thread");
	}
}
public static void main(String[] args) {
	System.out.println("Main Thread");
	DaemonThreds dt= new DaemonThreds();
	dt.setDaemon(true);
	dt.start();
}
}
