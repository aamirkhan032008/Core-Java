package com.collection;

import java.util.*;

public class LIsts {
public static void main(String[] args) {
	List<Integer> l=new ArrayList<>();
	l.add(10);
	l.add(20);
	l.add(2,30);
	l.add(10);
	l.add(20);
	l.add(null);
	l.add(null);
	System.out.println("original list: " +l);
	ListIterator<Integer> litr=l.listIterator();
	 while(litr.hasNext()) {
		 //System.out.println(litr.next());
		 Integer i=litr.next();
		 if(i==null) {
			 litr.remove();
			 System.out.println("removed: "+i);
			 continue;
		 }
		 if(i==30) {
			 litr.set(43);
			 System.out.println("set 30 -> 43 ");
			 litr.previous();
			 i=litr.next();
			 
		 }
		 if(i != null && i.equals(43)) {
			    litr.add(50);
			    System.out.println("added 50 after 43");
			}
	 }
	 System.out.println("updated list:"+l);
	 
	 System.out.println("Using previous listIterator...");
	 
	 ListIterator<Integer> litr1=l.listIterator(l.size());
	 while(litr1.hasPrevious()) {
		 System.out.println(litr1.previous());
	 }
	 System.out.println("Using iterator....");
	Iterator<Integer> itr2=l.iterator();
	while(itr2.hasNext()) {
		System.out.println(itr2.next());
	}
	System.out.println("using for each loop.....");
	for(Integer p:l) {
		System.out.println(p);
	}
}
}
