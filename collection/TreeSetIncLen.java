package com.collection;
import java.util.*;
public class TreeSetIncLen {
@SuppressWarnings({ "unchecked", "rawtypes" })
public static void main(String[] args) {
	TreeSet ts=new TreeSet<>(new ilComparator());
	ts.add("A");
	ts.add(new StringBuffer("ABC"));
	ts.add(new StringBuffer("AA"));
	ts.add("XX");
	ts.add("ABCD");
	ts.add("A");
	System.err.println(ts);
}
}
class ilComparator implements Comparator<Object>{
	public int compare(Object obj1,Object obj2) {
		String s1=obj1.toString();
		String s2=obj2.toString();
		int l1=s1.length();
		int l2=s2.length();
		if(l1<l2)
			return +1;
		if(l1>l2)
			return -1;
		else 
			return s1.compareTo(s2);
	}
}