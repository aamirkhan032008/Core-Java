package com.collection;

import java.util.*;

public class PriorityQueueDemo {
public static void main(String[] args) {
	//PriorityQueue<Integer> p=new PriorityQueue<>(Collections.reverseOrder());
	PriorityQueue<Integer> p=new PriorityQueue<>();
	//System.out.println(p.peek()); // null
	//System.out.println(p.element()); // NoSuchElementException
	for(int i=0; i<=10; i++) {
		p.offer(i);
	}
	System.out.println(p);
	System.out.println(p.poll());
		System.out.println(p);
//	while(!p.isEmpty()) {
//	    System.out.print(p.poll() + " ");
//	}
}
}