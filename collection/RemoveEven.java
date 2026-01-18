package com.collection;
import java.util.*;
public class RemoveEven {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(50);
	al.add(25);
	al.add(30);
	al.add(15);
	al.add(34);
	al.add(17);
	System.out.println(al);
	Iterator<Integer> itr=al.iterator();
	while(itr.hasNext()) {
		if(itr.next() % 2==0) {
			itr.remove();
		}
	}
	System.out.println(al);
}
}
