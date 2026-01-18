package com.map;

import java.util.*;

public class CustomiseSortTMap {
public static void main(String[] args) {
	TreeMap<String, Integer> t=new TreeMap<String, Integer>();
	t.put("x",10);
	t.put("a",28);
	t.put("z",20);
	t.put("l",40);
	System.out.println(t);
}
}
class MyComparator implements Comparator<Object>{
	public int compare(Object obj1,Object obj2) {
		String s1=obj1.toString();
		String s2=obj2.toString();
		return s2.compareTo(s1);
	}
}
