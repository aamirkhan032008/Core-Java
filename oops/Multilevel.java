package com.oops;

 class Account {
public void deposit() {
	System.out.println("deposit: 2000");
}
}
class SavingAccount extends Account{
	public void withdraw() {
		System.out.println("withdraw: 1500");
	}
}
class CurrentAccount extends SavingAccount{
	public void checkbalance() {
		System.out.println("balance: 500");
	}
}
public class Multilevel {

public static void main(String[] args) {
	  CurrentAccount obj=new CurrentAccount();
	  obj.deposit();
	  obj.withdraw();
	  obj.checkbalance();
}
}
