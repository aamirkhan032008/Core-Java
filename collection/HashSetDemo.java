package com.collection;

import java.util.*;

public class HashSetDemo {
public static void main(String[] args) {
	HashSet<Integer> as=new HashSet<>();
	as.add(10);
	as.add(76);
	as.add(65);
	as.add(42);
	as.add(null);
	as.add(null);
	System.out.println(as);
	System.out.println(as.contains(null));
	System.out.println("Size of HashSet is: "+as.size());
	as.remove(null);
	System.out.println(as);
	System.out.println(as.isEmpty());
	for(Integer i:as) {
		System.out.println(i);
		for(int a=0;i<as.size();a++) {
			System.out.println(a);
		}
	}
}
}
