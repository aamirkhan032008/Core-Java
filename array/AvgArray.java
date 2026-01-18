package com.array;

public class AvgArray {
public static void main(String[] args) {
	int[] arr= {80,60,50,10};
	int sum=0;
    for(int i=0;i<arr.length;i++) {
    	sum=sum+arr[i];
    }
    System.out.println(sum);
    double avg=(double) sum/arr.length;
    System.out.println(avg);
}
}
