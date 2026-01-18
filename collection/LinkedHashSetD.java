package com.collection;

import java.util.*;

public class LinkedHashSetD {
public static void main(String[] args) {
	LinkedHashSet<Integer> ls=new LinkedHashSet<Integer>();
	ls.add(10);
	ls.add(59);
	ls.add(78);
	ls.add(null);
	System.out.println(ls);
	ls.remove(null);
	System.out.println(ls);
	System.out.println(ls.contains(10));
	System.out.println(ls.size());
	for(Integer i:ls) {
		System.out.println(i);
		System.out.println("-------------------------");
		Iterator<Integer> itr=ls.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
}
