package com.collection;
import java.util.*;
public class SwapNo {
public static void main(String[] args) {
	ArrayList<String> al=new ArrayList<String>();
	al.add("Amaan");
	al.add("Khan");
	al.add("Arman");
	Collections.swap(al, 0, 2);
	System.out.println(al);
}
}
