package com.collection;
import java.util.*;
public class VectorsMethods {
public static void main(String[] args) {
	Vector<Integer> v=new Vector<>();
	v.add(100);
	v.add(1, 200);
	v.addElement(800);
	v.add(90);
	System.out.println(v);
	System.out.println(v.firstElement());
	System.out.println(v.lastElement());
	v.setElementAt(787, 3);
	System.out.println(v);
	v.removeElement(787);
	System.out.println(v);
	v.removeElementAt(2);
	System.out.println(v);
	System.out.println(v.capacity());
	Iterator<Integer> itr=v.iterator();
	while(itr.hasNext()) {
		System.out.println(itr.next());
	}
	for(int i=0;i<v.size();i++) {
		System.out.println(v.get(i));
	}
	for(Integer i:v) {
		System.out.println(i);
	}
	Enumeration<Integer> e=v.elements();
	while(e.hasMoreElements()) {
		System.out.println(e.nextElement());
	}
	ListIterator<Integer> litr=v.listIterator();
	while(litr.hasNext()) {
		System.out.println(litr.next());
	}
}
}
