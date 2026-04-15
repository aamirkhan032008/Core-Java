package com.multithreading;

class DeadlockRunnable {

    static final String resource1 = "Printer";
    static final String resource2 = "Scanner";

    public static void main(String[] args) {
        Runnable r1 = () -> {
            synchronized(resource1) {
                System.out.println("Thread 1 locked Printer");
                try { 
                	Thread.sleep(100);
                	} 
                catch(Exception e) {
                	e.printStackTrace();
                }
                synchronized(resource2) {
                    System.out.println("Thread 1 locked Scanner");
                }
            }
        };
        Runnable r2 = () -> {
            synchronized(resource2) {
                System.out.println("Thread 2 locked Scanner");
                try { 
                	Thread.sleep(100); 
                	} catch(Exception e) {
                		e.printStackTrace();
                	}
                synchronized(resource1) {
                    System.out.println("Thread 2 locked Printer");
                }
            }
        };
        new Thread(r1).start();
        new Thread(r2).start();
    }
}