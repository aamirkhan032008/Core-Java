package com.collection;
import java.util.*;
public class ReverseArrayListWithoutCollectionsReverse {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<Integer>();
	al.add(10);
	al.add(24);
	al.add(54);
	ArrayList<Integer> rev=new ArrayList<Integer>();
	for(int i=al.size()-1;i>=0;i--) {
		rev.add((al.get(i)));
	}
	System.out.println("Revered List: "+rev);
}
}
