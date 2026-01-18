package com.collection;

import java.util.HashSet;

public class RemoveduplicatesusingHashSet {
public static void main(String[] args) {
	int[] arr= {11,80,60,52,11,80,52};
	HashSet<Integer> hs =new HashSet<Integer>();
	for(Integer i: arr) {
		hs.add(i);
	}
	System.out.println("Unique Values: "+hs);
}
}
