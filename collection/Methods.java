package com.collection;

import java.util.*;

public class Methods {
	public static void main(String[] args) {
		List<String> li=new ArrayList<>();
		li.add("banana");
		li.add("mango");
		li.add("apple");
		li.add("orange");
		System.out.println(li);
		li.remove("banana");
		System.out.println(li);
		System.out.println(li.isEmpty());
		   li.removeAll(Arrays.asList("banana","orange"));
		 System.out.println(li);
		 li.clear();
		 System.out.println(li);
		 System.out.println(li.isEmpty());
	}
}
