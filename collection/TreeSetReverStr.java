package com.collection;
import java.util.*;
public class TreeSetReverStr {
@SuppressWarnings("unchecked")
public static void main(String[] args) {
	TreeSet<String> ts=new TreeSet<String>(new StrComparator());
	ts.add("Mohammad");
	ts.add("Sulaiman");
	ts.add("Aamir");
	ts.add("Khan");
	System.out.println(ts);
}
}
@SuppressWarnings("rawtypes")
class StrComparator implements Comparator{
	public int compare(Object obj1 , Object obj2) {
		String s1=obj1.toString();
		String s2 =(String)obj2;
		return -s1.compareTo(s2);
	}
}