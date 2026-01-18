package com.collection;
import java.util.*;
public class RemoveMidStack {
public static void main(String[] args) {
	Stack<Integer> st=new Stack<>();
	for(int i=1;i<=5;i++) 
		st.push(i);
	int mid=st.size()/2;
	st.remove(mid);
	System.out.println(st);
}
}
