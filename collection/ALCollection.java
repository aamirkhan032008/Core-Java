package com.collection;
import java.util.*;
public class ALCollection {
public static void main(String[] args) {
	List<Integer> list=List.of(4,3,2,1);
	ArrayList<Integer> al=new ArrayList<>(list);
	System.out.println("ArrayList(Collection): "+al);
	for(int i=0;i<=list.size();i++) {
		System.out.println(i);
	}
	for(Integer i:al) {
		System.out.println(i);
	}
	Collections.sort(al);
    System.out.println(al);
}
}
