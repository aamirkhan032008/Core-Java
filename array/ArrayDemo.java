package com.array;
public class ArrayDemo {
	 public static void main(String[] args) {
		int[] a = {5,3,9,3,1,8,5,2,9,4};    
		  for (int i = 0; i < a.length; i++)
		      for (int j = i + 1; j < a.length; j++)
		        if (a[i] < a[j]) {
		         int t = a[i];
		         a[i] = a[j]; 
		         a[j] = t;
		         }
		     else if (a[i] == a[j]) 
		        a[j] = -1;
		      for (int x : a)
		         if (x != -1) System.out.print(x + " ");
	 }
}
