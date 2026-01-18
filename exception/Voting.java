package com.exception;

import java.util.Scanner;

@SuppressWarnings("serial")
class YoungerAgeException extends RuntimeException{
	YoungerAgeException(){
		super("you are under age");
	}
	YoungerAgeException(String sms){
		super(sms);
	}
}
public class Voting {
	@SuppressWarnings("resource")
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age=sc.nextInt();
		try {
		if(age<18) {
			throw new YoungerAgeException();
		}
		else {
			System.out.println("You are elegible for vot");
		}
		}
		catch(YoungerAgeException e) {
			e.printStackTrace();
		}
		System.out.println("Hello");
	}

}
