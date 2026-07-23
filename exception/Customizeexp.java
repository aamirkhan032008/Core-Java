package com.exception;

import java.util.Scanner;

@SuppressWarnings("serial")
class TooYoungeRExp extends RuntimeException {
    TooYoungeRExp(String msg) {
        super(msg);
    }
}

@SuppressWarnings("serial")
class TooOldExp extends RuntimeException {
    TooOldExp(String msg) {
        super(msg);
    }
}

public class Customizeexp {

    @SuppressWarnings("resource")
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        if (age < 18) {
            throw new TooYoungeRExp("Please wait some more time, you will get the best match soon!!!");
        } else if (age > 60) {
            throw new TooOldExp("Your age has already crossed the marriage age, no chance of getting married!!");
        } else {
            System.out.println("Thanks for Registration, You will get match details by email!!!");
        }

    }
}