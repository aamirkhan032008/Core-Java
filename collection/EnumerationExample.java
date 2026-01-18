package com.collection;

import java.util.*;

public class EnumerationExample {
	public static void main(String[] args) {
		Vector<Integer> v=new Vector<>();
		v.add(143);
		v.add(109);	
		v.add(108);
		v.add(112);
		v.add(null);
		v.add(null);
		System.out.println(v);
		System.out.println("----------------------");
		Enumeration<Integer> e=v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		ListIterator<Integer> litr=v.listIterator();
		 while(litr.hasNext()) {
			 //System.out.println(litr.next());
			 Integer i=litr.next();
			 if(i==null||i==143) {
				 litr.remove();
				 System.out.println("removed: "+i);
				 continue;
			 }
			 if(i==108) {
				 litr.set(110);
				 System.out.println("set 108 -> 110 ");
				 litr.previous();
				 i=litr.next();
				 
			 }
			 if(i != null && i.equals(110)) {
				    litr.add(111);
				    System.out.println("added 110 after 111");
				}
		 }
		 System.out.println("updated list:"+v);
		 System.out.println("Using previous listIterator...");
		 
		 ListIterator<Integer> litr1=v.listIterator(v.size());
		 
		 while(litr1.hasPrevious()) {
			 System.out.println(litr1.previous());
		 }
		 System.out.println("Using iterator....");
		 
		Iterator<Integer> itr2=v.iterator();
		
		while(itr2.hasNext()) {
			System.out.println(itr2.next());
		}
		System.out.println("using for each loop.....");
		for(Integer p:v) {
			System.out.println(p);
	}
}
}
