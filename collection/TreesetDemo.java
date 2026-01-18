package com.collection;

	import java.util.*;
	
	public class TreesetDemo {
	public static void main(String[] args) {
		TreeSet<String> t=new TreeSet<String>();
		t.add("A");
		t.add("a");
		t.add("B");
		t.add("C");
		t.add("Z");
		System.out.println(t);
		System.out.println(t.lower("B"));
		System.out.println(t.floor("D"));
		System.out.println(t.ceiling("E"));
		System.out.println(t.higher("Z"));
		System.out.println(t.descendingSet());
	}
	}
