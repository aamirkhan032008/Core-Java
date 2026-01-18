package com.collection;

import java.util.*;

public class TreeSetD {
public static void main(String[] args) {
	TreeSet<StringBuffer> t=new TreeSet<>();
	t.add(new StringBuffer("A"));
	t.add(new StringBuffer("B"));
	t.add(new StringBuffer("C"));
	t.add(new StringBuffer("D"));
	System.out.println(t);
}
}
