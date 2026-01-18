package com.map;
import java.util.*;
public class RangeOperationofTree {
public static void main(String[] args) {
	TreeMap<Integer, String> t=new TreeMap<Integer, String>();
	for(int i=0;i<=10;i++) {
		t.put(i, "val "+i);
	}
	System.out.println(t.subMap(3, 7));
}
}
