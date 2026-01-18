package com.collection;
import java.util.*;
public class SecondLargest {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<>();
	al.add(10);
	al.add(50);
	al.add(80);
	al.add(30);
	Collections.sort(al);
	System.out.println("SecondLargest: "+al.get(al.size()-2));
}
}
