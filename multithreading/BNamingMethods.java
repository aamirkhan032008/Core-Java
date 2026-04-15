 package com.multithreading;

 public class BNamingMethods extends Thread{
 public void run() {
	System.out.println("Thread Task is executed by: "+ Thread.currentThread().getName());
 }
  public static void main(String[] args) {
	BNamingMethods t1=new BNamingMethods();
	System.out.println("Hello is printed by: "+ Thread.currentThread().getName());
	t1.setName("Aamir");
	t1.start();
	BNamingMethods t2=new BNamingMethods();
	t2.setName("Khan");
	t2.start();
	System.out.println("Main Thread: "+Thread.currentThread().isAlive());
    }
 }
