package com.collection;
import java.util.*;
public class ALInitialcapacity {
public static void main(String[] args) {
	ArrayList<String> al=new ArrayList<>(4);
	al.add("mohammad");
	al.add("Aamir");
	al.add("khan");
	al.add("Moiez");
	al.add("khan");
	System.out.println("initial capacity of Al: "+al);
	for(String st:al) {
		System.out.println("retrive: "+st);
	}
}
}
