package com.serialization;

import java.io.*;

class Parents {
	int i=10;
	 Parents() {
		System.out.println("Animal constructor called");
	}
}
@SuppressWarnings("serial")
class Childs extends Parents implements Serializable{
	int j=20;
	 Childs() {
		 System.out.println("Chils Constructor called");
	}
}
public class SeriaiwthInheritence1 {
public static void main(String[] args)throws Exception {
	Childs ch1=new Childs();
	ch1.i=888;
	ch1.j=999;
	FileOutputStream fos=new FileOutputStream("abc2.txt");
	ObjectOutputStream oos=new ObjectOutputStream(fos);
	oos.writeObject(ch1);
	
	System.out.println("Deserialization Started");
	
	FileInputStream fis=new FileInputStream("abc2.txt");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Childs ch2=(Childs)ois.readObject();
	
	System.out.println(ch2.i+"...."+ch2.j);
	
	oos.close();
	ois.close();
}
}
