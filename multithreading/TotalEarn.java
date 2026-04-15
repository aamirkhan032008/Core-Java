package com.multithreading;

class MoviesBook extends Thread{
	int total=0;
	public void run() {
		synchronized (this) {
			for (int i=1;i<=10;i++) {
				total=total+100;
			}
			this.notify();
		}
	}
}
public class TotalEarn {
	public static void main(String[] args) throws InterruptedException {
		MoviesBook mb =new MoviesBook();
      mb.start();
      
      synchronized (mb) {
		mb.wait();
	      System.out.println("Total Earning= "+mb.total+"Rs");
	}

	}
}
