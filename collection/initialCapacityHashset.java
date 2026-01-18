package com.collection;

import java.util.HashSet;
import java.util.Iterator;

public class initialCapacityHashset {
public static void main(String[] args) {
	HashSet<Integer> hs=new HashSet<Integer>(2);
	hs.add(14);
	hs.add(04);
	hs.add(null);
	System.out.println(hs);
	HashSet<Integer> hs1=new HashSet<Integer>(10, (float) 0.5);
	hs1.add(26);
	hs1.add(5678);
	hs1.add(null);
	hs1.addAll(hs);
	System.out.println(hs1);
	HashSet<Integer> hs2=new HashSet<>(hs1);
	hs2.add(59);
	hs2.add(20);
	hs2.add(4);
	System.out.println(hs2);
    Iterator<Integer> itr=hs2.iterator();
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}	
}
}
