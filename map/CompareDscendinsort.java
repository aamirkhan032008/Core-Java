package com.map;

import java.util.*;

public class CompareDscendinsort {
public static void main(String[] args) {
	TreeMap<Integer, String> t=new TreeMap<>(Comparator.reverseOrder());
	t.put(10, "Ten");
	t.put(30, "Thirty");
	t.put(50, "Fifty");
	t.put(60, "Sixty");
	System.out.println(t);
}
}
