package com.controlstatement;
import java.util.*;
import java.lang.Math;
public class DiseriumNumber {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a number: ");
	        int num = sc.nextInt();
	        int temp = num;
	        int sum = 0;
	        int len = String.valueOf(num).length();
	        while (temp > 0) {
	            int digit = temp % 10;
	            sum += (int)Math.pow(digit, len);
	            len--;
	            temp = temp / 10;
	        }
	        if (sum == num) {
	            System.out.println(sum+ ": is Disarium Number");
	        } else {
	            System.out.println(sum+": is Not a Disarium Number");
	        }
	        sc.close();
			    }
	    }