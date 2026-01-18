package com.collection;

import java.util.*;

public class ListMethods {
public static void main(String[] args) {
	List<String> li=new ArrayList<>();
	li.add("A");
	li.add("a");
	//li.add(2, "m");
	li.add("m");
	li.add("i");
	li.add("r");
	System.out.println(li);
	System.out.println(li.size());
	System.out.println(li.contains("a"));
	List<String> li2=new ArrayList<>();
	li2.add("Khan");
	System.out.println(li2);
	li.addAll(li2);
	System.out.println(li);
	li.addAll(5, li2);
	System.out.println(li);
	li.remove("Khan");
	System.out.println(li);
	System.out.println(li2.isEmpty());
    }
 }
