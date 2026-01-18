package com.map;
import java.util.*;
public class TreeMapEg {
public static void main(String[] args) {
	TreeMap<Integer, String> t=new TreeMap<Integer, String>();
	t.put(101,"aamir" );
	t.put(103,"khan" );
	t.put(100,"mohammad" );
	t.put(104,"gpm" );
	t.put(105,null);
	System.out.println(t);
}
}
