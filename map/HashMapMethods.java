package com.map;
import java.util.*;
import java.util.Map.Entry;
public class HashMapMethods {
public static void main(String[] args) {
	HashMap<String, Integer> hm=new HashMap<String, Integer>();
	hm.put("Aamir", 28);
	hm.put("aftab", 22);
	hm.put("saqlain", 10);
	hm.put("umar", 37);
	System.out.println(hm);
	System.out.println(hm.put("aftab", 11));
	Set<String> s=hm.keySet();
	System.out.println(s);
	Collection<Integer> c=hm.values();
	System.out.println(c);
	Set<Entry<String, Integer>> s1=hm.entrySet();
	System.out.println(s1);
	Iterator<Entry<String, Integer>> itr=s1.iterator();
	while(itr.hasNext()) {
		Entry<String, Integer> m1=(Map.Entry<String, Integer>)itr.next();
		System.out.println(m1.getKey() + "......."+ m1.getValue());
		if(m1.getKey().equals("Aamir")) {
			m1.setValue(101);
		}
	}
	System.out.println(hm);
}
}
