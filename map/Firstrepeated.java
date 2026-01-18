package com.map;
import java.util.*;
public class Firstrepeated {
public static void main(String[] args) {
	String s="java";
	LinkedHashMap<Character, Integer> m= new LinkedHashMap<Character, Integer>();
	for(char c:s.toCharArray()) {
		if(m.containsKey(c)) {
			System.out.println(c);
			break;
		}
		m.put(c, 1);
	}
}
}
