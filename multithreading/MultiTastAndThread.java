package com.multithreading;

class MThrad1 extends Thread{
	public void run() {
		System.out.println("Fisrt Thread Run");
	}
}
class MThread2 extends Thread{
	public void run() {
		System.out.println("Second Thread Run");
	}
}
public class MultiTastAndThread {
public static void main(String[] args) {
	MThrad1 t1=new MThrad1();
	t1.start();
	MThread2 t2=new MThread2();
	t2.start();
}
}
