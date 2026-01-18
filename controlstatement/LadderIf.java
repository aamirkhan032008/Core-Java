package com.controlstatement;

public class LadderIf {
	public static void main(String[] args) {
		int marks=90;
		//int marks=60;
		//int marks=40;
		//int marks=20;
		if(marks>=90) {
			System.out.println("Pass with A Grade");
		}
		else if (marks >=60) {
			System.out.println("pass with B Grade");
		}
		else if(marks>=35) {
			System.out.println("pass with C Grade");
		}
		else {
			System.out.println("failed");
		}
	}

}
