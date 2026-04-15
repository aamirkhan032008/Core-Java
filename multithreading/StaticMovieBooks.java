package com.multithreading;


class BookThreater{
  static int total_seats=20;
	static synchronized void bookseats(int seats) {
		if(total_seats>=seats) {
			System.out.println(seats+" seats booked successfully");
			total_seats=total_seats-seats;
			System.out.println("seats left: "+total_seats);
		}
		else {
			System.out.println(seats+" seats can not booked");
			System.out.println("seats left: "+total_seats);
		}
	}
}
class ThreadM1 extends Thread{
	BookThreater b;
	int seats;
	ThreadM1(BookThreater b,int seats){
		this.b=b;
		this.seats=seats;
	}
	public void run() {
		BookThreater.bookseats(seats);
	}
}
class ThreadM2 extends Thread{
	BookThreater b;
	int seats;
	ThreadM2(BookThreater b,int seats){
		this.b=b;
		this.seats=seats;
	}
	public void run() {
		BookThreater.bookseats(seats);
	}
}

 public class StaticMovieBooks {
	 
	public static void main(String[] args) {
		BookThreater b1=new BookThreater();
		ThreadM1 t1=new ThreadM1(b1, 7);
		t1.start();
		ThreadM1 t2=new ThreadM1(b1, 6);
		t2.start();
		
		//--------------------------//
		
		BookThreater b2=new BookThreater();
		ThreadM2 t3=new ThreadM2(b2, 5);
		t3.start();
		ThreadM2 t4=new ThreadM2(b2, 9);
		t4.start();
	
	}
 }
