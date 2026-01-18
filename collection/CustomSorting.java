package com.collection;

import java.util.*;

public class CustomSorting {
public static void main(String[] args) {
	SortedSet<Integer> ss=new TreeSet<Integer>(Collections.reverseOrder());
	ss.add(13);
	ss.add(15);
	ss.add(60);
	ss.add(20);
	System.out.println(ss);
	
	SortedSet<String> ss1=new TreeSet<>();
	ss1.add("zara");
	ss1.add("Aamir");
	ss1.add("Moiez");
	ss1.add("Khan");
	System.out.println(ss1);
	
}
}
