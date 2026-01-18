package com.collection;

import java.util.*;

public class ConvetArray {
public static void main(String[] args) {
	LinkedHashSet<Integer> ls=new LinkedHashSet<Integer>();
	ls.add(87);
	ls.add(67);
	ls.add(56);
	ls.add(null);
	Object[] arr=ls.toArray();
	System.out.println(Arrays.toString(arr));
}
}
