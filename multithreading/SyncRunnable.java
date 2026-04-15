package com.multithreading;

class Table{
	synchronized void printTable(int n) {
		for(int i=1;i<=10;i++) {
			System.out.println(Thread.currentThread().getName()+" : "+n*i);
			try {
				Thread.sleep(1000);
			}
			catch (Exception e) {
			e.printStackTrace();
			}
		}
	}
 }
 class Myrunable implements Runnable{
	Table t;
	int number;
	Myrunable(Table t,Integer number){
		this.t=t;
		this.number=number;
	}
	public void run() {
		t.printTable(number);
	}
  }
 public class SyncRunnable {
  public static void main(String[] args) {
	Table table=new Table();
	Thread t1=new Thread(new Myrunable(table, 5));
	Thread t2=new Thread(new Myrunable(table, 10));
	t1.start();
	t2.start();
}
}