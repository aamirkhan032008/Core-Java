package com.collection;
import java.util.*;
public class CountFrequency {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(10);
	al.add(20);
	al.add(10);
	for(Integer i:new HashSet<>(al)) {
		System.out.println(i+ " occurs "+Collections.frequency(al, i));
	}
	}
}
