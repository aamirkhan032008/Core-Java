package com.exception;

@SuppressWarnings("serial")
class UnderAgeException extends RuntimeException {

    UnderAgeException(String msg) {
        super(msg);
    }
}
public class Customex {
    static void checkAge(int age) {
        if (age < 18) {
            throw new UnderAgeException("Not allowed: Age is below 18");
        }
        System.out.println("allowed");
    }
    public static void main(String[] args) {
        try {
            checkAge(16);
        } catch (UnderAgeException e) {
            System.out.println(e.getMessage());
        }
        //System.out.println("hii.");
    }
}
