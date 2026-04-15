package com.serialization;

import java.io.*;

@SuppressWarnings("serial")
class Parent implements Serializable{
	int i=10;
}
@SuppressWarnings("serial")
class Child extends Parent{
	int j=20;
}
public class SeriaiwthInheritence {
public static void main(String[] args) throws Exception {
	Child ch1=new Child();
	System.out.println(ch1.i+"...."+ch1.j);
	
	FileOutputStream fos=new FileOutputStream("abc2.txt");
	ObjectOutputStream oos=new ObjectOutputStream(fos);
	oos.writeObject(ch1);
	
	FileInputStream fis=new FileInputStream("abc2.txt");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Child ch2=(Child)ois.readObject();
	
	System.out.println(ch2.i+"...."+ch2.j);
	oos.close();
	ois.close();
}
}
