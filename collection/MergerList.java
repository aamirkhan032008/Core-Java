package com.collection;
import java.util.*;
public class MergerList {
public static void main(String[] args) {
	ArrayList<String> al=new ArrayList<String>();
	al.add("Aamir");
	al.add("Khan");
	
	ArrayList<String> al2=new ArrayList<String>();
	al2.add("Moiez");
	al2.add("Khan");
	
	al.addAll(al2);
	System.out.println("Merged List: "+al);
}
}
