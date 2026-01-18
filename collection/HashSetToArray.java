package com.collection;

import java.util.*;

public class HashSetToArray {
public static void main(String[] args) {
	HashSet<Integer> hs=new HashSet<>();
	hs.add(80);
	hs.add(78);
	hs.add(60);
	Object[] arr=hs.toArray();
	System.out.println(Arrays.toString(arr));
}
}
