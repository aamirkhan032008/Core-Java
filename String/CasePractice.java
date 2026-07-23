package com.String;

import java.util.Scanner;

public class CasePractice {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter Your City Name");
	
	String name=sc.nextLine().toLowerCase().trim();
	
	if(name.equals("kashmir")) {
		System.out.println("Assalamualaikun leyhari.....");
	}
	else if(name.equals("mumbai")){
		System.out.println("Hello Mumbaiker....");
	}
	else if(name.equals("hydrabad")) {
		System.err.println("Hello Hydrabadi Adaab.....");
	}
	else {
		System.out.println("Please enter a vlaid city name");
	}
	sc.close();
}
}
