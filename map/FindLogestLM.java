package com.map;
import java.util.*;
public class FindLogestLM {
public static void main(String[] args) {
	String[] word= {"java","is","very","powerful"};
	LinkedHashMap<String, Integer> m=new LinkedHashMap<String, Integer>();
	for(String w:word) 
		m.put(w,w.length());
	String max="";
	for(String str:m.keySet())
		if(str.length()>max.length())
			max=str;
	System.out.println(max);
}
}
