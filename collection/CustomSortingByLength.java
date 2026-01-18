package com.collection;

import java.util.*;

public class CustomSortingByLength {
public static void main(String[] args) {
	SortedSet<String> ss =new TreeSet<String>((a,b)->a.length()-b.length());
	ss.add("Aamir");
    ss.add("Moiz");
    ss.add("Khan");
    ss.add("Ali");
		System.out.println(ss);
}
}
