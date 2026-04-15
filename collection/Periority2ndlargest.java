package com.collection;
import java.util.*;
public class Periority2ndlargest {
	public static void main(String[] args) {
		PriorityQueue<Integer> p= new PriorityQueue<Integer>(Collections.reverseOrder());
		p.add(11);
		p.add(39);
		p.add(6);
		p.add(13);
	//	System.out.println(p);
     	p.poll();
		//System.out.println(p);
		System.err.println(p.peek());
	}
}
