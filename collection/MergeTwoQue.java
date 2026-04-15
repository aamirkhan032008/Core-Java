package com.collection;
import java.util.*;
public class MergeTwoQue {
public static void main(String[] args) {
	PriorityQueue<Integer> p=new PriorityQueue<>();
	p.add(80);
	p.add(52);
	p.add(11);
	PriorityQueue<Integer> p1=new PriorityQueue<>();
	p1.add(60);
	p1.add(50);
	p1.addAll(p);
	System.out.println(p1);
	}
}
