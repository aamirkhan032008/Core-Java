package com.map;
import java.util.*;
public class HmtoTreeMap {
public static void main(String[] args) {
	HashMap<Integer,String> hm=new HashMap<>();
	hm.put(28, "Aamir");
	hm.put(29, "Khan");
	TreeMap<Integer,String> t=new TreeMap<>(hm);
	System.out.println(t);
}
}
