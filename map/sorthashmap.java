package com.map;
import java.util.*;
public class sorthashmap {
public static void main(String[] args) {
	HashMap<Integer, String> hm=new HashMap<Integer, String>();
	hm.put(2, "a");
	hm.put(1, "b");
	hm.put(3, "c");
	LinkedHashMap<Integer, String>m=new LinkedHashMap<Integer, String>(hm);
	System.out.println(hm);
}
}
