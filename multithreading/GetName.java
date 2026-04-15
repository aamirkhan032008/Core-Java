package com.multithreading;

public class GetName {
	public static void main(String[] args) {
		System.out.println("Hello");
		System.out.println(Thread.currentThread().getPriority());
		System.out.println(Thread.currentThread());
		System.out.println(Thread.currentThread().getName());
		Thread.currentThread().setName("Aamir");
		System.out.println("New Thread Name: "+ Thread.currentThread().getName());
//		System.out.println(10/0);
	}
}
