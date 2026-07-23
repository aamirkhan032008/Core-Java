package com.array;

public class ChangeArray {
public static void main(String[] args) {
	
	        int[] arr = {10, 20, 30};

	        change(arr);

	        System.out.println(arr[0]);
	    }

	    static void change(int[] arr) {
	        //arr[0] = 100;
	    	 arr = new int[]{100, 200, 300};
	    }
	}