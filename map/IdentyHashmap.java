package com.map;

import java.util.*;

public class IdentyHashmap {
@SuppressWarnings("removal")
public static void main(String[] args) {
	HashMap<Integer, String> m1=new HashMap<Integer, String>();
	IdentityHashMap<Integer, String> m=new IdentityHashMap<Integer, String>();
	Integer i1=new Integer(28);
	Integer i2=new Integer(28);
	m.put(i1, "Aamir");
	m.put(i2, "Khan");
	m1.put(i1, "Aamir");
	m1.put(i2, "Khan");
	System.out.println("HashMap = "+ m1);
	System.out.println("IdentityHashMap = "+ m);
	System.out.println("hashMap size: "+ m1.size());
	System.out.println("IdentityHashMap size: "+ m.size());
	
}
}
