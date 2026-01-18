package com.collection;
import java.util.*;
public class UniqStack {
public static void main(String[] args) {
	Stack<Integer> st=new Stack<>();
	System.out.println(st.empty());
	st.push(10);
	st.push(20);
	st.push(30);
	System.out.println("Stack: "+st);
	System.out.println("Searched: "+st.search(10));
	System.out.println("Top Element: "+st.peek());
	int popped =st.pop();
	System.out.println("Popped: "+ popped);
	System.out.println(st.empty());
	System.out.println(st.capacity());
}
}
