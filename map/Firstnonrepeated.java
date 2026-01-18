package com.map;
import java.util.*;
public class Firstnonrepeated {
public static void main(String[] args) {
	String s="aamir";
	LinkedHashMap<Character, Integer>m=new LinkedHashMap<Character, Integer>();
	for(char c:s.toCharArray()) {
		m.put(c,m.getOrDefault(c,0)+1);

	}		
	for(char c :m.keySet()) {
		if(m.get(c)==1) {
			System.out.println(c);
			break;
		}
	}
}
}
