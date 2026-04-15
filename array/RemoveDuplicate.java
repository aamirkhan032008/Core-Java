package com.array;

import java.util.HashSet;

public class RemoveDuplicate {
public static void main(String[] args) {
	int[] arr= {2,1,3,2,3,4,5,6,7,8,5};
	HashSet<Integer> hs=new HashSet<>();
	for(int num: arr) {
	hs.add(num);
	}
	System.out.println(hs);
}
}
