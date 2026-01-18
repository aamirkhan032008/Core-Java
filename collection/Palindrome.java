package com.collection;
import java.util.*;
public class Palindrome{
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(1);
	al.add(2);
	al.add(3);
	al.add(2);
	al.add(1);
	ArrayList<Integer> rev=new ArrayList<Integer>(al);
	Collections.reverse(rev);
	
	if(al.equals(rev)) {
		System.out.println("Palindrome: "+rev);
	}
	else {
		System.out.println("Not Palindrome: "+rev);
	}	
}
}
