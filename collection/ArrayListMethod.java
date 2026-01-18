package com.collection;
import java.util.*;
public class ArrayListMethod {
public static void main(String[] args) {
	List<String> al=new ArrayList<>();
    al.add("Moiez");
    al.add("Aamir");
    al.add("Khan");
    System.out.println(al);
    System.out.println(al.get(1));
    al.set(0, "Mohammad");
    System.out.println(al);
    al.remove(2);
    System.out.println(al);
    System.out.println( al.contains("Aamir"));
    Collections.reverse(al);
    System.out.println(al);
    Collections.sort(al);
    System.out.println(al);
}
}
