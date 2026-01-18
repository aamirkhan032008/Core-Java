package com.collection;
import java.util.*;
public class LinkedListEx {
public static void main(String[] args) {
		LinkedList<Integer> lk=new 	LinkedList<>();	
		lk.add(100);
		lk.add(200);
		lk.add(300);
		lk.add(400);
		System.out.println(lk);
		lk.addFirst(null);
		lk.addLast(null);
		System.out.println(lk);
		System.out.println(lk.getFirst());
		System.out.println(lk.getLast());
		lk.removeFirst();
		System.out.println(lk);
		lk.removeLast();
		System.out.println(lk);
		for(Integer i:lk) {
			System.out.println(i);
		}		
}
}
