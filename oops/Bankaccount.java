package com.oops;

import java.util.Scanner;

class AccountRbi {
    private double balance;
    AccountRbi(double deposit) {
        this.balance = deposit;
    }
    void checkBalance() {
        System.out.println("Current Balance: " + balance);
    }
    void addBalance(double amount) {
    	if(amount>0) {
        balance += amount;
        System.out.println("Amount Added: " + amount);
    }
    	else {
    		System.out.println("amount can be greater than zore");
    	}
    }
    void withdrawBalance(double amount) {
        if (amount <= balance && amount>=0) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
}
public class Bankaccount {
    public static void main(String[] args) {

        AccountRbi ac = new AccountRbi(1000);
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n1 = Check Balance");
            System.out.println("2 = Add Balance");
            System.out.println("3 = Withdraw Balance");
            System.out.println("4 = Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    ac.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to add: ");
                    double add = sc.nextDouble();
                    ac.addBalance(add);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    ac.withdrawBalance(withdraw);
                    break;
                case 4:
                    System.out.println("Thank you! Visit again.");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 4);
        sc.close();
    }
}