package com.collection;
import java.util.*;
public class StringRev {
public static void main(String[] args) {
	String str="Aamir";
	Stack<Character> st=new Stack<>();
	for(char ch:str.toCharArray()) {
		st.push(ch);
	}
	while(! st.isEmpty()) {
		System.out.println(st.pop());
	}
}
}
