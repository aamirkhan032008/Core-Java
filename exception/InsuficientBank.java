package com.exception;
@SuppressWarnings("serial")
class InsufficientBalanceException extends Exception{
	public InsufficientBalanceException(String sms) {
		super(sms);
	}
}
public class InsuficientBank {
	static int balance=1000;
	static void withdraw(int amount) throws InsufficientBalanceException {
		if(amount>balance) {
			throw new InsufficientBalanceException("Insufficient Balance!");
		}
		else {
			balance-=amount;
			System.out.println("Withdrawal successful. Remaining: \" + balance");
		}
	}
	
public static void main(String[] args) {
	try {
		withdraw(1500);
	}
	catch(InsufficientBalanceException e) {
		System.out.println(e.getMessage());
	}
}
}
