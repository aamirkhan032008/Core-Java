package com.collection;

import java.util.*;

public class TresComparator {
@SuppressWarnings("unchecked")
public static void main(String[] args) {
	TreeSet<Integer> t=new TreeSet<Integer>(new MyComparator());
	t.add(10);
	t.add(0);
	t.add(15);
	t.add(20);
	t.add(20);
	System.out.println(t);
}
}@SuppressWarnings("rawtypes")
class MyComparator implements Comparator{
	public int compare(Object obj1,Object obj2) {
		Integer i1=(Integer)obj1;
		Integer i2=(Integer)obj2;
		//return i1.compareTo(i2);
		return -i1.compareTo(i2);
		//return i2.compareTo(i1);
		//return -i2.compareTo(i1);
		//return +1;
		//return -1;
		//return 0;
		/*if(i1<i2)
			return +1;
		else if(i1>i2)
			return-1;
		else
			return 0;*/
	}
}

