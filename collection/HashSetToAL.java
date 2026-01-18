package com.collection;

import java.util.ArrayList;
import java.util.HashSet;

public class HashSetToAL {
public static void main(String[] args) {
	HashSet<Integer> hs=new HashSet<Integer>();
	hs.add(87);
	hs.add(95);
	hs.add(27);
	ArrayList<Integer> al=new ArrayList<>(hs);
	System.out.println(al);
}
}
