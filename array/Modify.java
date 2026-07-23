package com.array;

public class Modify {

	    public static void main(String[] args) {

	        int[] arr = {10, 20};

	        modify(arr);

	        System.out.println(arr[0]);
	        System.out.println(arr[1]);
	    }

	    static void modify(int[] arr) {

	        arr[0] = 99;

	        arr = new int[]{50, 60};

	        arr[1] = 100;
	    }
	}
