package com.collection;
import java.util.*;
public class LdCollection {
public static void main(String[] args) {
	List<String> list=List.of("Aamir","Khan");
	LinkedList<String> ll=new LinkedList<>(list);
	System.out.println(ll);
	for(String str:ll ) {
		System.out.println(str);
	}
 }
 }
