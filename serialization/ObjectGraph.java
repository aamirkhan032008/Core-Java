package com.serialization;

import java.io.*;

@SuppressWarnings("serial")
class Dog implements Serializable{
	Cat c=new Cat();
}
@SuppressWarnings("serial")
class Cat implements Serializable {
	Rat r=new Rat();
}

@SuppressWarnings("serial")
class Rat implements Serializable{
	
	int j=20;
}
public class ObjectGraph {
public static void main(String[] args) throws Exception {
	Dog d1=new Dog();
	FileOutputStream fos=new FileOutputStream("abc2.txt");
	ObjectOutputStream oos=new ObjectOutputStream(fos);
	oos.writeObject(d1);
	
	FileInputStream fis=new FileInputStream("abc2.txt");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Dog d2=(Dog)ois.readObject();
	System.out.println(d2.c.r.j);
	
	oos.close();
	ois.close();
}
}
