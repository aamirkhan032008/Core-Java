package com.multithreading;
class Methods extends Thread{
	public void run() {
		System.out.println("Running Thread - "+Thread.currentThread().getName());
		
		System.out.println("Is Daemon Thread - "+Thread.currentThread().isDaemon());
		
		System.out.println("Periority - "+ Thread.currentThread().getPriority());
		
		System.out.println("Yielding Thread - ");
		Thread.yield();
		
		try {
			
			System.out.println("Thread sleeping.....");
			Thread.sleep(2000);
			
		}
		catch (InterruptedException e) {
			System.out.println("Thread interrupter while sleeping");
		}
		
		System.out.println("Is Interrupted - "+ Thread.currentThread().isInterrupted());
		
		System.out.println("Thread finished execution\n");
		
	}
}
public class ThreadAllMetods {
	public static void main(String[] args) {
		System.out.println("Main Thread - "+ Thread.currentThread().getName());
		
		Methods mt = new Methods();
		
		mt.setName("Worker-Thread");
		
		mt.setPriority(Thread.MAX_PRIORITY);
		
		mt.setDaemon(true);
		
		System.out.println("md Alive Before Start - "+mt.isAlive());
		
		mt.start();
		System.out.println("md Alive After Start - "+mt.isAlive());
		
		mt.interrupt();
		
		try {
			mt.join();
		}
		catch (InterruptedException e) {
			System.out.println("Main Thread Interrupted");
		}
		
		System.out.println("Main Thread interrupted status - "+Thread.interrupted());
		
		System.out.println("Main Thread finished");
	}

}