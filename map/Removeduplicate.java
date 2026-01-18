package com.map;
import java.util.*;
public class Removeduplicate {
public static void main(String[] args) {
	String s="programming";
	LinkedHashMap<Character,Integer> m=new LinkedHashMap<Character, Integer>();
	for(char c:s.toCharArray()) {
		m.put(c, 2);
	}
	System.out.println(m.keySet());
}
}