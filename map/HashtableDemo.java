package com.map;
import java.util.*;
class Temp1{
	int i;
	Temp1(int i){
		this.i=i;
	}
	public int hashCode() {
		return i;
//		return i%9;
	}
	public String toString() {
		return i+"";
	}
}
public class HashtableDemo {
public static void main(String[] args) {
	Hashtable<Temp1, String>h=new Hashtable<Temp1, String>();
	h.put(new Temp1(5), "A");
	h.put(new Temp1(2), "B");
	h.put(new Temp1(6), "C");
	h.put(new Temp1(15), "D");
	h.put(new Temp1(23), "E");
	h.put(new Temp1(16), "F");
	System.out.println(h);
}
}
