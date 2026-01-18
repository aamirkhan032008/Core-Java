package com.controlstatement;

public class Sum {
public static void main(String[] args) {
	int a=121;
	int tem=a;
	int rev=0;
	while(a>0) {
		int digit=a%10;
		rev=rev*10+digit;
		a/=10;
	}
	if(rev==tem) 
	System.out.println("polindrome");	
	else 
		System.out.println("not polindrome");

}
}
