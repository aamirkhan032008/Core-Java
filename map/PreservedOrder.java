package com.map;
import java.util.*;
public class PreservedOrder {
public static void main(String[] args) {
	int[] a= {1,3,4,2,5,6,4,5,2,3};
	LinkedHashMap<Integer, Integer> m=new LinkedHashMap<Integer, Integer>();
	for(int n:a) {
		m.put(n, 1);
	}
	TreeMap<Integer, Integer> t=new TreeMap<Integer, Integer>(m);
	System.out.println(t.keySet());
}
}
