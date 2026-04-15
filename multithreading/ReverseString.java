package com.multithreading;

class ReverseTask implements Runnable{
	String part;
	String result="";
	ReverseTask(String part){
		this.part=part;
	}
	public void run() {
		StringBuilder sb=new StringBuilder(part);
		result=sb.reverse().toString();
	}
	public String getResult() {
		return result;
	}
}
public class ReverseString {
public static void main(String[] args) throws Exception{
	String input="MULTHITHREADING";
	int mid=input.length()/2;
	String part1=input.substring(0,mid);
	String part2=input.substring(mid);
	ReverseTask task1=new ReverseTask(part1);
	ReverseTask task2=new ReverseTask(part2);
	Thread t1 =new Thread(task1);
	Thread t2 =new Thread(task2);
	t1.start();
	t2.start();
	
	t1.join();
	t2.join();
	String result=task2.getResult()+task1.getResult();
	System.out.println("Original: "+input);
	System.out.println("Reversed: "+result);
}
}
