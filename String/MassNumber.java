package com.String;
public class MassNumber {
public static void main(String[] args) {
	String num="7509726894764";
	if(num.length()>4) {
		char[] charArray=num.toCharArray();
		for(int i=0;i<num.length()-4;i++) {
			charArray[i]='x';
		}
		num=new String(charArray);
	}
	 System.err.println(num);
}
}
