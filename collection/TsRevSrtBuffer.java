package com.collection;
import java.util.*;
public class TsRevSrtBuffer {
public static void main(String[] args) {
	TreeSet<StringBuffer> ts=new TreeSet<StringBuffer>(new SbComparator());
	ts.add(new StringBuffer("A"));
	ts.add(new StringBuffer("Z"));
	ts.add(new StringBuffer("U"));
	ts.add(new StringBuffer("L"));
	System.out.println(ts);
}
}
class SbComparator implements Comparator<Object>{
	public int compare(Object obj1,Object obj2) {
	String s1=obj1.toString();
	String s2=obj2.toString();
	//return -s1.compareTo(s2);
	return s2.compareTo(s1);
}
}