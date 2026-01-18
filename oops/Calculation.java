package com.oops;
class My_Calculation  {
	int z;
	public void multiplication(int x,int y) {
		z=x*y;
		System.out.println("product of given number:"+z);
	}	
 }
public class Calculation extends My_Calculation{
     public void addition(int x,int y) {
	    z=x+y;
	System.out.println("sum of given number is:"+z);	
   }
public void subtraction(int x, int y) {
	z=x-y;
	System.out.println("sub of given number is:"+z);
 }
public static void main(String[] args) {
	int a=10,b=50;
	Calculation sub=new Calculation();
	sub.addition(a, b);
	sub.subtraction(a, b);
	sub.multiplication(a, b);
  }
}
