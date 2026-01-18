package com.array;

public class AnonymousArray {
public static void main(String[] args) {
	AnonymousArray.sum(new int[][] {{20,30,50},{50,40,10}});
 }
  static void sum(int[][] no) {
	int total=0;
	for(int i[]:no) {
		for(int j:i)
		total+=j;
	}
	System.out.println(total);
}
}
