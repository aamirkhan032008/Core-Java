package com.map;
import java.util.*;
class Temp{
	public String toString() {
		return "Temp";
	}
	public void finalize() {
		System.out.println("Finaize method called");
	}
}
public class WeakHashmap {
public static void main(String[] args) throws InterruptedException  {
	//HashMap<Temp, String> m=new HashMap<Temp, String>();
	WeakHashMap<Temp, String> m=new WeakHashMap<Temp, String>();
	Temp t=new Temp();
	m.put(t, "Aamir");
	System.out.println(m);
	t=null;
	System.gc();
	Thread.sleep(50);
	System.out.println(m);
}
}
