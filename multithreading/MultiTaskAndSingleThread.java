package com.multithreading;
class Mthread1{
  public void run() {
	  System.out.println("Task1 is Running ");
  }
}
class Mthread2 {
	public void run() {
		System.out.println("Task2 is  Running");
	}
}
class CustomThread extends Thread{
	Mthread1 t1;
	Mthread2 t2;
	CustomThread(Mthread1 t1, Mthread2 t2){
		this.t1=t1;
		this.t2=t2;
	}
	public void run() {
		t1.run();
		t2.run();
	}
}
public class MultiTaskAndSingleThread{
	public static void main(String[] args) {
		Mthread1 obj1=new Mthread1();
		Mthread2 obj2=new Mthread2();
		
		CustomThread t =new CustomThread(obj1,obj2);
		t.start();
	}
}
