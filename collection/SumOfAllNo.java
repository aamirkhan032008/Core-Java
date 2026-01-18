package com.collection;
import java.util.*;
public class SumOfAllNo {
public static void main(String[] args) {
	ArrayList<Integer> al=new ArrayList<>();
	al.add(10);
	al.add(20);
	al.add(30);
	al.add(40);
	System.out.println(al);
	int sum=0;
	for(int n:al) {
		sum+=n;
	}
	System.out.println(sum);
}
}
