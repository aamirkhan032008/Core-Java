package com.map;
import java.util.*;
public class HighandLowkeys {
public static void main(String[] args) {
	TreeMap<Integer,String> t=new TreeMap<>();
	t.put(46, "umar");
	t.put(33, "shadab");
	t.put(22,"aftab");
	t.put(28, "aamir");
	t.put(10, "saqlain");
	System.out.println(t);
	System.out.println("First key: "+t.firstKey());
	System.out.println("Last key: "+t.lastKey());
	
}
}
