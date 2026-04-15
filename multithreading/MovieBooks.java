package com.multithreading;

class BookTheaterSeat{
	int total_seats=10;
//	synchronized void bookseak(int seats) {
	void bookseak(int seats) {
		System.out.println("Hii: "+ Thread.currentThread().getName());
		System.out.println("Hii: "+ Thread.currentThread().getName());
		System.out.println("Hii: "+ Thread.currentThread().getName());
		System.out.println("Hii: "+ Thread.currentThread().getName());
   synchronized (this) {
	   if(total_seats>=seats) {
			System.out.println(seats + " Seats Booked SuccessFully");
			total_seats=total_seats-seats;
			System.out.println("Seats left: "+ total_seats);	
		}
		else {
			System.out.println("Sorry seats can not be booked....!!");
			System.out.println("Seats left: "+ total_seats);
		}
  }		
		System.out.println("Hii: "+ Thread.currentThread().getName());
		System.out.println("Hii: "+ Thread.currentThread().getName());
		System.out.println("Hii: "+ Thread.currentThread().getName());
		System.out.println("Hii: "+ Thread.currentThread().getName());

	}
}
public class MovieBooks extends Thread{
	static BookTheaterSeat b;
	int seats;
public void run() {
	b.bookseak(seats);
}
public static void main(String[] args) {
	b =new BookTheaterSeat();
	MovieBooks aamir=new MovieBooks();
	aamir.seats=7;
	aamir.start();
	MovieBooks khan=new MovieBooks();
	khan.seats=6;
	khan.start();
}
}
