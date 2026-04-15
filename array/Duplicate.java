 package com.array;

public class Duplicate {
public static void main(String[] args) {
	int[] arr= {2,2,3,3,4,5,6,5,};
	for(int i=0;i<arr.length;i++) {
		 boolean printedBefore = false;
		 for(int k = 0; k < i; k++) {
             if(arr[k] == arr[i]) {
                 printedBefore = true;
                 break;
             }
         }
         if(printedBefore) {
             continue;
         }
		for(int j=i+1;j<arr.length;j++) {
			if(arr[i]!= arr[j]) {
				System.out.println(arr[i]);
				break;
			}		
		}
	}
}
}
