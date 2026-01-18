package com.map;
import java.util.*;
public class CustomSorting {
public static void main(String[] args) {
	TreeMap<String, Integer> t=new TreeMap<String, Integer>((a,b)->b.compareTo(a));
	t.put("Aamir", 28);
	t.put("khan", 01);
	System.out.println(t);
}
}
