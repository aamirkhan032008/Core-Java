package com.collection;

import java.util.*;

public class PriorityQComparator {
public static void main(String[] args) {
	PriorityQueue<String> p=new PriorityQueue<>(15,new MyComparatorpriorty());
	p.offer("A");
	p.offer("Z");
	p.offer("L");
	p.offer("B");
	System.out.println(p);
}
}
class MyComparatorpriorty implements Comparator<Object>{
	public int compare(Object obj1,Object obj2) {
		String s1=(String) obj1;
		String s2=obj2.toString();
		return s2.compareTo(s1);
	}
}