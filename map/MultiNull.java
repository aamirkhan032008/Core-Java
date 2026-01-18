package com.map;
import java.util.*;
public class MultiNull {
	public static void main(String[] args) {
        /*IdentityHashMap<Integer, String> map = new IdentityHashMap<>();
        Integer a=new Integer(null);
        Integer b=new Integer(null);
        Integer c=new Integer(null);*/
		IdentityHashMap<Object, String> map = new IdentityHashMap<>();
		Object a=new Object();
		Object b=new Object();
		Object c=new Object();
		Object d="";
        map.put(a, "First");
        map.put(b, "Second");
        map.put(c, "Third");
        map.put(d, "fourth");
        //System.out.println(map);
        map.forEach((k,v) -> System.out.println("null = " + v));
        System.out.println("IdentityHashMap Size: " + map.size());
    }
}
