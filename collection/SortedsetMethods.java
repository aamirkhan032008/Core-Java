package com.collection;

import java.util.*;

public class SortedsetMethods {
public static void main(String[] args) {
	SortedSet<Integer> ss=new TreeSet<Integer>();
	ss.add(69);
	ss.add(87);
	ss.add(43);
	ss.add(20);
	ss.add(10);
	ss.add(15);
	System.out.println(ss);
	System.out.println("First Element: "+ss.first());
	System.out.println("Last Element: "+ss.last());
	System.out.println("HeadSet: "+ss.headSet(43));
	System.out.println("TailSet: "+ss.tailSet(43));
	System.out.println("Subset: "+ss.subSet(43, 87));
	System.out.println("Comparator: "+ss.comparator());
}
}
