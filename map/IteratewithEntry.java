package com.map;
import java.util.*;
public class IteratewithEntry {
public static void main(String[] args) {
	TreeMap<Integer, String>t=new TreeMap<Integer, String>();
	t.put(32, "S");
	t.put(28, "A");
	for(Map.Entry<Integer, String> e:t.entrySet()) {
		System.out.println(e.getKey()+"="+e.getValue());
	}
}
}
