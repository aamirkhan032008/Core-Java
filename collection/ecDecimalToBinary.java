package com.collection;
import java.util.*;
public class ecDecimalToBinary {
public static void main(String[] args) {
	int num=18;
	Stack<Integer> st=new Stack<Integer>();
	while(num>0) {
		st.push(num%2);
		num/=2;
	}
	while(! st.isEmpty()) {
		System.out.print(st.pop());
	}
}
}
