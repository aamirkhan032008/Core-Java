package com.collection;
import java.util.*;
public class CopyStack {
public static void main(String[] args) {
	Stack<Integer> st1 =new Stack<>();
	st1.push(10);
	st1.push(40);
	st1.push(null);
	st1.push(80);
	Stack<Integer> st2=new Stack<Integer>();
	for(Integer i:st1) {
		st2.push(i);
	}
	System.out.println("Original Stack: "+st1);
	System.out.println("Copy Stack: "+st2);
}
}
