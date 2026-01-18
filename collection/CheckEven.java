package com.collection;
import java.util.*;
public class CheckEven {
public static void main(String[] args) {
	ArrayList<Integer> list=new ArrayList<Integer>();
	list.add(9);
	list.add(18);
	list.add(27);
	list.add(36);
	for(Integer i:list) {
		if(i%2==0) {
			System.out.println("Even Number: "+i);
		}
	}
}
}