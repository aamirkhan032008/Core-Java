package com.collection;
import java.util.*;
public class SortStack {
public static void main(String[] args) {
	Stack<Integer> st=new Stack<>();
	st.push(60);
	st.push(56);
	st.push(43);
	st.push(19);
	st.push(7);
	 System.out.println("Before sorting: "+st);
	 ArrayList<Integer> al=new ArrayList<Integer>(st);
	 Collections.sort(al);
	 st.clear();
	 for(Integer i: al) {
		st.push(i);
	 }
	 System.out.println("After Sorting: "+st);
}
}