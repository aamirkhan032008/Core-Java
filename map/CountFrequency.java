package com.map;
import java.util.*;
public class CountFrequency {
public static void main(String[] args) {
	int[] arr= {1,2,2,3,3,3};
	TreeMap<Integer, Integer> t=new TreeMap<Integer, Integer>();
	for(int n:arr) 
		t.put(n, t.getOrDefault(n, 0)+1);
		System.out.println(t);
	
	}
}
