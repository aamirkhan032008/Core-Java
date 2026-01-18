package com.collection;

import java.util.Stack;

public class SyackDemo {
public static void main(String[] args) {
	Stack<String> s=new Stack<>();
	s.push("Mohammad");
	s.push("Aamir");
	s.push("Khan");
	s.push(null);
	System.out.println(s);
	System.out.println(s.pop());
	System.out.println(s);
	System.out.println(s.peek());
	System.out.println(s);
	System.out.println(s.search("Khan"));
	System.out.println(s.empty());	
}
}
