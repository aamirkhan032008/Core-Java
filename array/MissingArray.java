package com.array;
import java.util.Arrays;
public class MissingArray {
	 public static void main(String[] args) {
	        int[] arr = {1,15,3, 5, 6,8};
	        Arrays.sort(arr);
	        System.out.println("Missing numbers:");
	        for (int i = 0; i < arr.length - 1; i++) {
	            int current = arr[i];
	            int next = arr[i + 1];
	            for (int num = current + 1; num < next; num++) {
	                System.out.print(num + " ");
	            }
	        }
	    }
    }
