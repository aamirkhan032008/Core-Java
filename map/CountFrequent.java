package com.map;
import java.util.*;
public class CountFrequent {
public static void main(String[] args) {
	String s="banana";
	LinkedHashMap<Character, Integer> m=new LinkedHashMap<Character, Integer>();
	for(char c:s.toCharArray()) {
		m.put(c, m.getOrDefault(c,0)+1);
	}
	System.out.println(m);
}
}
