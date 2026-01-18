package com.array;

public class BubbleSort {
public static void main(String[] args) {
	int[] a= {37,2,30,20,13,6};
	//String[] a= {"Khan","Aamir"};
	int temp;
	//String temp;
	for(int i=0;i<a.length;i++) {
		//int flag=0;
		for(int j=0;j<a.length-i-1;j++) {
			//if(a[j]>a[j+1]) 
			//if(a[j].compareTo(a[j+1])>0)
			if(a[j]>a[j+1])
		  {
				temp=a[j];
				a[j]=a[j+1];
				a[j+1]=temp;
				// flag=1;
			}
		 }
		/*if(flag==0) {
			break;
		}*/
	}
	for(int i=0;i<a.length;i++) {
		System.out.print(a[i]+",");
	}
}
}
