package com.multithreading;

class PrintNumbers {
    int num = 1;
    int limit = 10;
    synchronized void printOdd() {
        while (num <= limit) {
            if (num % 2 == 0) {
                try { 
                    wait(); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Odd: " + num);
                num++;
                notify();
            }
        }
    }
    synchronized void printEven() {
        while (num <= limit) {
            if (num % 2 != 0) {
                try { 
                    wait(); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                System.out.println("Even: " + num);
                num++;
                notify();
            }
        }
    }
}
public class OddEvenThread {
    public static void main(String[] args) {
        PrintNumbers pn = new PrintNumbers();
        Thread t1 = new Thread(() -> pn.printOdd());
        Thread t2 = new Thread(() -> pn.printEven());
        t1.start();
        t2.start();
    }
}