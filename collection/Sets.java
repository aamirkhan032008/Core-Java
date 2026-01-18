package com.collection;
import java.util.*;

public class Sets {
public static void main(String[] args) {
	Set<Integer> s=new HashSet<>();
	s.add(100);
	s.add(200);
	s.add(300);
	s.add(400);
	s.add(100);
	s.add(null);
	s.add(null);
	System.out.println(s);
	Iterator<Integer> itr=s.iterator();
	
	while(itr.hasNext()) {
		//System.out.println(itr.next());
		Integer a=itr.next();
		if(a == null||a==300) {
			itr.remove();
			System.out.println("removed: "+ a);	
		}
	}
	System.out.println("updated: "+ s);
	System.out.println("using for each loop....");
	for(Integer i:s) {
		System.out.println(i);
	}
	}
}
