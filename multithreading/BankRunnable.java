package com.multithreading;

class BankAccount {
    int balance = 1000;
    synchronized void withdraw(int amount) {
        if(balance >= amount) {
           System.out.println(Thread.currentThread().getName() + " withdrawing");
           balance -= amount ;
           System.out.println("Remaining Balance: " +balance);
     }
      else {
           System.out.println(Thread.currentThread().getName() + " Insufficient Balance");
        }
    }
 }
class CustomerRunnable implements Runnable {
    BankAccount acc;
    CustomerRunnable (BankAccount acc) {
        this.acc = acc;
     }
    public void run(){
        acc.withdraw(800);
     }
  }

 public class BankRunnable {

    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        Thread t1 = new Thread(new CustomerRunnable(account), "Customer-1");
        Thread t2 = new Thread(new CustomerRunnable(account), "Customer-2");
        t1.start();
        t2.start();
    }
}