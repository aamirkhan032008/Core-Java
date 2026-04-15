package com.serialization;

import java.io.*;

@SuppressWarnings("serial")
class Dogs implements Serializable {
  	int i=10;
  	transient int j=20;
}
public class SerializeDemo {
public static void main(String[] args)throws Exception{
	Dogs d1=new Dogs();
	FileOutputStream fos =new FileOutputStream("abc2.txt");
	ObjectOutputStream oos=new ObjectOutputStream(fos);
	oos.writeObject(d1);
	
	FileInputStream fis=new FileInputStream("abc2.txt");
	ObjectInputStream ois=new ObjectInputStream(fis);
	Dogs d2=(Dogs)ois.readObject();
	
	System.out.println(d2.i+"....."+d2.j);
	
	oos.close();
	ois.close();
}
}
