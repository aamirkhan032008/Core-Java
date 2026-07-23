package com.array;

public class Args {
public static void main(String[] args) {
//	for(int i=0;i<=args.length;i++) {
//	System.out.println(args[i]);
//}
	String[] argh= {"X","Y","Z"};
    args=argh;
	for(String s: args) {
		System.out.println(s);
	}
}
}
