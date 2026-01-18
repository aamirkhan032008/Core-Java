package com.collection;
import java.util.*;
public class ALDefault {
 public static void main(String[] args) {
	ArrayList<String> al=new ArrayList<>();
	al.add("Mohammad");
	al.add("Aamir");
	al.add("Khan");
	System.out.println("Default: "+al);
	for(String st:al) {
		System.out.println(st);
	}
}
}
