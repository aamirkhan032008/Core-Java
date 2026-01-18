package com.collection;

import java.util.*;

public class LinkedHashSetToLinkedList {
public static void main(String[] args) {
	LinkedHashSet<Integer> ls=new LinkedHashSet<Integer>();
	ls.add(89);
	ls.add(54);
	ls.add(45);
	ls.add(null);
	LinkedList<Integer> ll=new LinkedList<Integer>(ls);
	System.out.println(ll);
}
}
