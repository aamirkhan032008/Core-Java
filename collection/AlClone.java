package com.collection;
import java.util.ArrayList;
public class AlClone {
	
	    public static void main(String[] args) {
	        ArrayList<String> list1 = new ArrayList<>();
	        list1.add("Aamir");
	        list1.add("Moiez");

	        @SuppressWarnings("unchecked")
			ArrayList<String> list2 = (ArrayList<String>) list1.clone();

	        System.out.println("Original: " + list1);
	        System.out.println("Cloned: " + list2);
	    }
	}
