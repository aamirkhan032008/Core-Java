package com.oops;
class Worker implements Cloneable{
	int id=10;
	String name ="work";
	public java.lang.Object clone() throws CloneNotSupportedException{
		return super.clone();
	}
}
public class CloneMethods {
public static void main(String[] args) throws Exception {
	Worker wr=new Worker();
	Worker wr2=(Worker) wr.clone();
	System.out.println(wr2.id+" "+ wr2.name);
}
}
