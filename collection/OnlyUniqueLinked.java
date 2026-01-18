package com.collection;

import java.util.*;

public class OnlyUniqueLinked {
public static void main(String[] args) {
	int[] arr= {9,9,87,78,2,2,};
	LinkedHashSet<Integer> ls=new LinkedHashSet<Integer>();
	for(int i: arr) {
		ls.add(i);
	}
	System.out.println(ls);
}
}
